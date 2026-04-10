package com.educenter.educenterback.mapper;

import com.mosofty.rh.dto.request.RequirementDetailsDTO;
import com.mosofty.rh.dto.response.CandidateDetailsDTO;
import com.mosofty.rh.dto.response.RequirementAssignmentDTO;
import com.mosofty.rh.model.RequirementAssignment;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

@Component
public class RequirementAssignmentMapper {

    private final ModelMapper modelMapper = new ModelMapper();

    public RequirementAssignmentDTO toDto(RequirementAssignment assignment) {
        RequirementAssignmentDTO.RequirementAssignmentDTOBuilder dtoBuilder = RequirementAssignmentDTO.builder()
                .id(assignment.getId())
                .assignedAt(assignment.getAssignedAt());

        if (assignment.getRequirement() != null) {
            RequirementDetailsDTO reqDTO = RequirementDetailsDTO.builder()
                    .id(assignment.getRequirement().getId())
                    .title(assignment.getRequirement().getTitle())
                    .description(assignment.getRequirement().getDescription())
                    .requirementDate(assignment.getRequirement().getRequirementDate())
                    .startDate(assignment.getRequirement().getStartDate())
                    .build();
            dtoBuilder.requirement(reqDTO);
        }

        if (assignment.getCandidate() != null) {
            CandidateDetailsDTO candidateDTO = CandidateDetailsDTO.builder()
                    .id(assignment.getCandidate().getId())
                    .email(assignment.getCandidate().getEmail())
                    .firstName(assignment.getCandidate().getFirstName())
                    .lastName(assignment.getCandidate().getLastName())
                    .title(assignment.getCandidate().getTitle())
                    .currentSalary(assignment.getCandidate().getCurrentSalary())
                    .tjm(assignment.getCandidate().getTjm())
                    .cv(assignment.getCandidate().getCv())
                    .build();
            dtoBuilder.candidate(candidateDTO);
        }

        return dtoBuilder.build();
    }

    public RequirementAssignment toEntity(RequirementAssignmentDTO dto) {
        return modelMapper.map(dto, RequirementAssignment.class);
    }
}