package com.educenter.educenterback.dto.request;

import com.mosofty.rh.enums.HalfDayType;
import com.mosofty.rh.enums.TimesheetEntryType;
import com.mosofty.rh.enums.TimesheetStatus;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import javax.persistence.*;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class TimesheetDTO {
    private Long id;
    private Long candidateId;
    private Integer year;
    private Integer month;
    private String status;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private List<TimesheetEntryDTO> entries;
}
