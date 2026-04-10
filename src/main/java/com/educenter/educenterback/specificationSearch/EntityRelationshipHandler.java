package com.educenter.educenterback.specificationSearch;

import com.mosofty.rh.dto.request.SearchDto;
import org.springframework.stereotype.Service;

import javax.persistence.ManyToOne;
import javax.persistence.OneToOne;
import javax.persistence.criteria.*;
import java.lang.annotation.Annotation;
import java.lang.reflect.Field;

@Service
public class EntityRelationshipHandler<T> {

	public Predicate handleRelationField(Root<T> root, CriteriaBuilder criteriaBuilder, SearchDto requestDto,
										 Class<? extends Annotation> relationType) {
		Join<T, Object> join = root.join(requestDto.getColumn(), JoinType.LEFT);

		// Exemple d'utilisation du type de relation
		if (relationType == ManyToOne.class) {
			// Gérer le cas ManyToOne
			Path<String> fieldNamePath = join.get("name");
			return criteriaBuilder.like(fieldNamePath, "%" + requestDto.getValue() + "%");
		} else if (relationType == OneToOne.class) {
			// Gérer le cas OneToOne
			Path<String> fieldIdPath = join.get("name");
			return criteriaBuilder.like(fieldIdPath, requestDto.getValue());
		}

		// Cas par défaut ou ManyToMany
		Path<String> fieldNamePath = join.get("name");
		return criteriaBuilder.like(fieldNamePath, "%" + requestDto.getValue() + "%");
	}

	public boolean isFieldAnnotatedWith(Class<?> entityClass, String fieldName,
										Class<? extends Annotation> annotationClass) {
		try {
			Field field = entityClass.getDeclaredField(fieldName);
			return field.isAnnotationPresent(annotationClass);
		} catch (NoSuchFieldException e) {
			return false;
		}
	}
}


