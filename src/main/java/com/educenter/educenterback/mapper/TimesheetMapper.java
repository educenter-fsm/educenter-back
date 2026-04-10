package com.educenter.educenterback.mapper;

import com.mosofty.rh.dto.request.CreateTimesheetRequestDTO;
import com.mosofty.rh.dto.request.TimesheetDTO;
import com.mosofty.rh.dto.request.TimesheetEntryDTO;
import com.mosofty.rh.dto.request.TimesheetSummaryDTO;
import com.mosofty.rh.enums.TimesheetEntryType;
import com.mosofty.rh.model.Timesheet;
import com.mosofty.rh.model.TimesheetEntry;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

import java.util.stream.Collectors;

@Component
public class TimesheetMapper {

    private final ModelMapper modelMapper = new ModelMapper();

    public Timesheet toEntity(CreateTimesheetRequestDTO createRequest) {
        return modelMapper.map(createRequest, Timesheet.class);
    }

    public TimesheetDTO toDto(Timesheet timesheet) {
        TimesheetDTO dto = modelMapper.map(timesheet, TimesheetDTO.class);

        if (timesheet.getEntries() != null) {
            dto.setEntries(timesheet.getEntries().stream()
                    .map(this::toEntryDto)
                    .collect(Collectors.toList()));
        }

        return dto;
    }

    public TimesheetEntryDTO toEntryDto(TimesheetEntry entry) {
        TimesheetEntryDTO entryDTO = modelMapper.map(entry, TimesheetEntryDTO.class);

        entryDTO.setHalfDay(entry.getHalfDay() != null ? entry.getHalfDay().name() : null);
        entryDTO.setType(entry.getType().name());

        if (entry.getType() == TimesheetEntryType.MISSION && entry.getRequirement() != null) {
            entryDTO.setRequirementId(entry.getRequirement().getId());
        }

        return entryDTO;
    }

    public TimesheetEntry toEntryEntity(TimesheetEntryDTO entryDTO) {
        return modelMapper.map(entryDTO, TimesheetEntry.class);
    }

    public TimesheetSummaryDTO toSummaryDto(Timesheet timesheet) {
        return modelMapper.map(timesheet, TimesheetSummaryDTO.class);
    }
}