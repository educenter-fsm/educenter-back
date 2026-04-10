package com.educenter.educenterback.dto.response;

import com.mosofty.rh.dto.request.ContactRequestDto;
import com.mosofty.rh.enums.RequirementStatus;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class RequirementResponseDto {

    private Long id;

    private String title;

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

    private ContactRequestDto contactId;
}

