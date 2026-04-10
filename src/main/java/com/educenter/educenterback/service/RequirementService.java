package com.educenter.educenterback.service;


import com.mosofty.rh.dto.request.RequirementRequestDto;
import com.mosofty.rh.dto.request.UserCreationMessage;
import com.mosofty.rh.dto.response.RequirementResponseDto;
import com.mosofty.rh.dto.response.RequirementUpdatedDto;
import com.mosofty.rh.dto.response.UploadedCvDto;
import com.mosofty.rh.emitter.EventEmitter;
import com.mosofty.rh.enums.RequirementStatus;
import com.mosofty.rh.exception.ContactNotFoundException;
import com.mosofty.rh.exception.RequirementsNotFoundException;
import com.mosofty.rh.mapper.RequirementMapper;
import com.mosofty.rh.model.*;
import com.mosofty.rh.repository.*;
import com.mosofty.rh.service.impl.IRequirementService;
import lombok.RequiredArgsConstructor;
import lombok.extern.log4j.Log4j;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import javax.transaction.Transactional;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
public class RequirementService implements IRequirementService {

    private final RequirementRepository requirementRepository;
    private final ContactsRepository contactRepository;
    private final RequirementUploadedCvsRepository requirementUploadedCvsRepository;
    private final RequirementCvAssociationRepository requirementCvAssociationRepository;
    private final RequirementMapper requirementMapper;
    private final RequirementAssignmentRepository requirementAssignmentRepository;
    private final CandidateRepository candidateRepository;
    private final EventEmitter eventEmitter;

    @Value("${spring.kafka.topic.user-creation}")
    private String userCreationTopic;

    @Override
    public Page<Requirements> getAllRequirementsWithPagination(int page, int size) {
        PageRequest pageRequest = PageRequest.of(page, size, Sort.by(Sort.Direction.DESC, "id"));
        return requirementRepository.findAll(pageRequest);
    }

    @Override
    public List<Requirements> getAllRequirements() {
        return requirementRepository.findAll();
    }

    @Override
    public RequirementResponseDto addRequirement(RequirementRequestDto requestDto) {
        Optional<Contacts> contactOptional = contactRepository.findById(requestDto.getContactId());
        if (!contactOptional.isPresent()) {
            throw new IllegalArgumentException("Le contact ID fourni n'existe pas.");
        }

        Requirements newRequirement = new Requirements();

        newRequirement.setTitle(requestDto.getTitle());
        newRequirement.setType(requestDto.getType());
        newRequirement.setReference(requestDto.getReference());
        newRequirement.setDescription(requestDto.getDescription());
        newRequirement.setRequiredCriteria(requestDto.getRequiredCriteria());
        newRequirement.setTools(requestDto.getTools());
        newRequirement.setDomains(requestDto.getDomains());
        newRequirement.setSector(requestDto.getSector());
        newRequirement.setLocation(requestDto.getLocation());
        newRequirement.setRequirementDate(requestDto.getRequirementDate());
        newRequirement.setStartDate(requestDto.getStartDate());
        newRequirement.setRequirementStatus(requestDto.getRequirementStatus());
        newRequirement.setWeightedRevenueExclTax(requestDto.getWeightedRevenueExclTax());
        newRequirement.setActivePosition(requestDto.getActivePosition());

        newRequirement.setContact(contactOptional.get());

        newRequirement = requirementRepository.save(newRequirement);

        return requirementMapper.toDto(newRequirement);

    }

    @Override
    public Requirements getRequirementById(Long id) {
        return requirementRepository.findById(id)
                .orElseThrow(() -> new ContactNotFoundException("Requirement with ID " + id + " not found"));
    }

    @Override
    public Requirements updateRequirement(Long id, RequirementUpdatedDto requirementUpdatedDto) {
        Requirements requirements = requirementRepository.findById(id)
                .orElseThrow(() -> new ContactNotFoundException("Requirement with ID " + id + " not found"));


        Requirements requirement = requirementMapper.updateEntityFromDto(requirementUpdatedDto);
        requirement.setId(id);
        return requirementRepository.save(requirement);
    }

    @Override
    public List<Requirements> addCvsToMultipleRequirements(List<Long> requirementIds, List<String> cvKeys,
                                                           String uploadedBy, String emailCandidate) {
        List<Requirements> updatedRequirements = new ArrayList<>();

        for (Long requirementId : requirementIds) {

            Requirements requirement = requirementRepository.findById(requirementId)
                    .orElseThrow(() -> new RequirementsNotFoundException("Requirement with ID " + requirementId + " not found"));

            boolean candidateCvExists = requirement.getCvAssociations().stream()
                    .anyMatch(association -> emailCandidate.equals(association.getCv().getMailCandidate()));
            if (candidateCvExists) {
                log.info("Skipping CV association for requirement ID {}: candidate with email {} already has a CV",
                        requirementId, emailCandidate);
                updatedRequirements.add(requirement);
                continue;
            }

            List<String> existingKeys = requirement.getCvAssociations().stream()
                    .map(association -> association.getCv().getFileKey())
                    .collect(Collectors.toList());

            for (String key : cvKeys) {
                if (!existingKeys.contains(key)) {
                    RequirementUploadedCvs cv = requirementUploadedCvsRepository.findByFileKey(key)
                            .orElseGet(() -> {
                                RequirementUploadedCvs newCv = new RequirementUploadedCvs();
                                newCv.setFileKey(key);
                                newCv.setUploadedBy(uploadedBy);
                                newCv.setMailCandidate(emailCandidate);
                                return requirementUploadedCvsRepository.save(newCv);
                            });

                    RequirementCvAssociation association = new RequirementCvAssociation();
                    association.setRequirement(requirement);
                    association.setCv(cv);
                    requirementCvAssociationRepository.save(association);
                    requirement.getCvAssociations().add(association);
                } else {
                    log.info("CV with fileKey {} already associated with requirement ID {}", key, requirementId);
                }
            }
            updatedRequirements.add(requirementRepository.save(requirement));
        }

        log.info("Updated {} requirements with CVs for candidate email: {}", updatedRequirements.size(), emailCandidate);
        return updatedRequirements;
    }
    public List<UploadedCvDto> getUploadedCvsByRequirementId(Long id) {
        Requirements requirement = requirementRepository.findById(id)
                .orElseThrow(() -> new RequirementsNotFoundException("Requirement with ID " + id + " not found"));

        List<RequirementCvAssociation> cvAssociations = requirement.getCvAssociations();

        boolean isRequirementAssigned = requirementAssignmentRepository.existsByRequirementId(id);

        return cvAssociations.stream()
                .map(association -> {
                    RequirementUploadedCvs cv = association.getCv();
                    if (cv != null) {
                        return new UploadedCvDto(cv.getId(),cv.getFileKey(),cv.getCreatedAt(),isRequirementAssigned,cv.getUploadedBy(),cv.getMailCandidate());
                    }
                    return null;
                })
                .filter(Objects::nonNull)
                .collect(Collectors.toList());
    }


    @Transactional
    public RequirementAssignment assignRequirementToCandidate(Long requirementId, String assignedToEmail) {
        Requirements requirement = requirementRepository.findById(requirementId)
                .orElseThrow(() -> new RequirementsNotFoundException("Le besoin avec l'ID " + requirementId + " n'a pas été trouvé"));

        if (assignedToEmail == null || assignedToEmail.trim().isEmpty()) {
            throw new IllegalArgumentException("L'email d'affectation est requis.");
        }

        Optional<Candidate> candidate = candidateRepository.findByEmail(assignedToEmail);
        if (candidate.isEmpty()) {
            throw new IllegalArgumentException("Aucun candidat trouvé avec l'email : " + assignedToEmail);
        }

        RequirementAssignment assignment = new RequirementAssignment();
        assignment.setRequirement(requirement);
        assignment.setCandidate(candidate.get());

        RequirementAssignment savedAssignment = requirementAssignmentRepository.save(assignment);

        requirement.setRequirementStatus(RequirementStatus.CLOSED);
        requirementRepository.save(requirement);


        return savedAssignment;
    }
}