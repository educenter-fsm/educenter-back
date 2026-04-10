package com.educenter.educenterback.repository;

import com.mosofty.rh.model.Candidate;
import com.mosofty.rh.model.Timesheet;
import com.mosofty.rh.model.TimesheetEntry;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface TimesheetEntryRepository extends JpaRepository<TimesheetEntry, Long> {
    @Modifying
    @Query(value = "DELETE FROM timesheet_entry WHERE timesheet_id = :timesheetId AND DAYOFWEEK(date) IN (1, 7)", nativeQuery = true)
    void deleteWeekendEntriesByTimesheetId(@Param("timesheetId") Long timesheetId);
}
