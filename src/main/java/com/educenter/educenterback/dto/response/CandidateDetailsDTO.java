package com.educenter.educenterback.dto.response;

import com.mosofty.rh.dto.request.RequirementDetailsDTO;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class CandidateDetailsDTO {
    private Long id;
    private String email;
    private String firstName;
    private String lastName;
    private String title;
    private String currentSalary;
    private String tjm;
    private String cv;

}