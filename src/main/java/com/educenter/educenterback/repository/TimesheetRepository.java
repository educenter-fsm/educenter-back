package com.educenter.educenterback.repository;

import com.mosofty.rh.model.Candidate;
import com.mosofty.rh.model.Timesheet;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface TimesheetRepository extends JpaRepository<Timesheet, Long> {
    Optional<Timesheet> findByCandidateAndYearAndMonth(Candidate candidate, Integer year, Integer month);
}
