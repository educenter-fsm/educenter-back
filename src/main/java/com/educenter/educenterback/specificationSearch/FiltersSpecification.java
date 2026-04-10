package com.educenter.educenterback.specificationSearch;

import com.mosofty.rh.dto.request.SearchDto;
import com.mosofty.rh.dto.request.SearchRequest;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import javax.persistence.ManyToMany;
import javax.persistence.ManyToOne;
import javax.persistence.OneToOne;
import javax.persistence.criteria.*;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

@Service
public class FiltersSpecification<T> {
	private final EntityRelationshipHandler<T> entityRelationshipHandler;

    public FiltersSpecification(EntityRelationshipHandler<T> entityRelationshipHandler) {
        this.entityRelationshipHandler = entityRelationshipHandler;
    }

    public List<SearchDto> fillSearchDtoList(Class<?> entityClass, SearchRequest request) {
		List<SearchDto> searchDtoList = new ArrayList<>();
		Field[] fields = entityClass.getDeclaredFields();

		// Gérer les filtres AND
		for (Map<String, String> andField : request.getAndFields()) {
			for (Map.Entry<String, String> entry : andField.entrySet()) {
				addSearchDto(fields, entry, searchDtoList, "AND");
			}
		}

		// Gérer les filtres OR
		for (Map<String, String> orField : request.getOrFields()) {
			for (Map.Entry<String, String> entry : orField.entrySet()) {
				addSearchDto(fields, entry, searchDtoList, "OR");
			}
		}

		return searchDtoList;
	}

	private void addSearchDto(Field[] fields, Map.Entry<String, String> entry, List<SearchDto> searchDtoList, String logicalOperator) {
		String fieldName = entry.getKey();
		String fieldValue = entry.getValue();

		Arrays.stream(fields).forEach(field -> {
			if (fieldName.equals(field.getName())) {
				String fieldType = field.getType().getSimpleName();

				if (fieldType.equalsIgnoreCase("Boolean")) {
					if (fieldValue.equalsIgnoreCase("true") || fieldValue.equalsIgnoreCase("false")) {
						boolean value = Boolean.parseBoolean(fieldValue);
						searchDtoList.add(new SearchDto(field.getName(), Boolean.toString(value), fieldType, false, null, logicalOperator));
					} else {
						throw new IllegalArgumentException("Invalid value for boolean field: " + fieldValue);
					}
				} else {
					searchDtoList.add(new SearchDto(field.getName(), fieldValue, field.getType().getSimpleName(), false, null, logicalOperator));
				}
			}
		});
	}



	public Specification<T> getSearchSpecification(List<SearchDto> searchDtos, Class<?> entityClass) {
		return (root, query, criteriaBuilder) -> {
			List<Predicate> andPredicates = new ArrayList<>();
			List<Predicate> orPredicates = new ArrayList<>();

			DynamicJoin<T, Object> dynamicJoin = new DynamicJoin<>();

			searchDtos.forEach(requestDto -> {
				Predicate predicate = null;

				if (entityRelationshipHandler.isFieldAnnotatedWith(entityClass, requestDto.getColumn(), ManyToMany.class)) {
					predicate = entityRelationshipHandler.handleRelationField(root, criteriaBuilder, requestDto, ManyToMany.class);
				} else if (entityRelationshipHandler.isFieldAnnotatedWith(entityClass, requestDto.getColumn(), ManyToOne.class)) {
					predicate = entityRelationshipHandler.handleRelationField(root, criteriaBuilder, requestDto, ManyToOne.class);
				} else if (entityRelationshipHandler.isFieldAnnotatedWith(entityClass, requestDto.getColumn(), OneToOne.class)) {
					predicate = entityRelationshipHandler.handleRelationField(root, criteriaBuilder, requestDto, OneToOne.class);
				} else if (Boolean.TRUE.equals(requestDto.getIsJoinTable())) {
					Join<T, Object> join = dynamicJoin.getJoin(requestDto, root);
					Path<Object> path = join.get(requestDto.getColumn());
					predicate = criteriaBuilder.like(path.as(String.class), "%" + requestDto.getValue() + "%");
				} else {
					predicate = handleBasicField(root, criteriaBuilder, requestDto);
				}

				// Add prédicates in list (AND/OR)
				if ("OR".equalsIgnoreCase(requestDto.getLogicalOperator())) {
					orPredicates.add(predicate);
				} else {
					andPredicates.add(predicate);
				}
			});

			// Combine prédicate AND and OR
			Predicate finalPredicate = criteriaBuilder.and(andPredicates.toArray(new Predicate[0]));
			if (!orPredicates.isEmpty()) {
				finalPredicate = criteriaBuilder.and(finalPredicate, criteriaBuilder.or(orPredicates.toArray(new Predicate[0])));
			}
			query.distinct(true);

			return finalPredicate;
		};
	}


	private Predicate handleBasicField(Root<T> root, CriteriaBuilder criteriaBuilder, SearchDto requestDto) {
		if ("Boolean".equalsIgnoreCase(requestDto.getType())) {
			try {
				Boolean booleanValue = Boolean.parseBoolean(requestDto.getValue());
				return criteriaBuilder.equal(root.get(requestDto.getColumn()), booleanValue);
			} catch (Exception e) {
				throw new IllegalArgumentException("Invalid boolean value: " + requestDto.getValue() + " for field: " + requestDto.getColumn());
			}
		} else {
			return criteriaBuilder.like(root.get(requestDto.getColumn()).as(String.class), "%" + requestDto.getValue() + "%");
		}
	}




	public static class DynamicJoin<T, R> {

		public Join<T, R> getJoin(SearchDto requestDto, Root<T> root) {
			String joinTableName = Boolean.TRUE.equals(requestDto.getIsJoinTable()) ? requestDto.getJoinTable()
					: requestDto.getColumn();
			try {
				return root.join(joinTableName, JoinType.LEFT);
			}
			catch (IllegalArgumentException e) {
				throw new IllegalArgumentException("Invalid join table name: " + joinTableName, e);
			}
		}

	}


}
