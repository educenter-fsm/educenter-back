package com.educenter.educenterback.dto.request;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CreateTimesheetRequestDTO {
    private Integer year;
    private Integer month;
    private List<TimesheetEntryDTO> entries;
}
