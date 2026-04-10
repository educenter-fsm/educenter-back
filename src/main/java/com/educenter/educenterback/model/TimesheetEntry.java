package com.educenter.educenterback.model;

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

@Entity
@Table(name = "timesheet_entry")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class TimesheetEntry {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "timesheet_id", nullable = false)
    private Timesheet timesheet;

    @Column(nullable = false)
    private LocalDate date;

    @Enumerated(EnumType.STRING)
    private HalfDayType halfDay;

    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private TimesheetEntryType type;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "requirement_id")
    private Requirements requirement;

    @Column
    private String absenceReason;

    @Column
    private String internalActivity;

    @Column(nullable = false)
    private Double hoursWorked;

    @Column
    private String comment;
}