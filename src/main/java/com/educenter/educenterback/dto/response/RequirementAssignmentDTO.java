package com.educenter.educenterback.dto.response;

import com.mosofty.rh.dto.request.RequirementDetailsDTO;
import com.mosofty.rh.dto.request.RequirementRequestDto;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class RequirementAssignmentDTO {
    private Long id;
    private RequirementDetailsDTO requirement;
    private CandidateDetailsDTO candidate; // Nouveau champ pour les détails du candidat
    private LocalDateTime assignedAt;
}
