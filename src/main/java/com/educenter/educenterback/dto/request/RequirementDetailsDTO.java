package com.educenter.educenterback.dto.request;

import com.mosofty.rh.enums.RequirementStatus;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class RequirementDetailsDTO {

    private Long id;

    private String title;

    private String description;

    private LocalDate requirementDate;

    private LocalDate startDate;

}
