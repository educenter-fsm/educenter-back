package com.educenter.educenterback.dto.request;

import com.mosofty.rh.enums.RequirementStatus;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;
import java.math.BigDecimal;
import java.time.LocalDate;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
public class RequirementRequestDto {

    @NotEmpty(message = "Title should not be empty")
    private String title;

    @NotEmpty(message = "Type should not be empty")
    private String type;

    private String reference;

    private String description;

    private String requiredCriteria;

    private String tools;

    private String domains;

    private String sector;

    private String location;

    private LocalDate requirementDate;

    private LocalDate startDate;

    private BigDecimal weightedRevenueExclTax;

    private Boolean activePosition;

    private RequirementStatus requirementStatus;

    private Long contactId;

}

