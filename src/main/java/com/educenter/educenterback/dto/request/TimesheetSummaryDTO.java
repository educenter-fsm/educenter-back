package com.educenter.educenterback.dto.request;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.Map;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class TimesheetSummaryDTO {
    private Long id;
    private Long candidateId;
    private Integer year;
    private Integer month;
    private Map<Long, Double> workedDaysByRequirement;
    private Map<String, Double> absenceDaysByReason;
    private Double internalDays;
}
