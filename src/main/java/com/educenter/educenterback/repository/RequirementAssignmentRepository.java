package com.educenter.educenterback.repository;


import com.mosofty.rh.model.Candidate;
import com.mosofty.rh.model.RequirementAssignment;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface RequirementAssignmentRepository extends JpaRepository<RequirementAssignment, Long> {

    boolean existsByRequirementId(Long id);

    List<RequirementAssignment> findByCandidate(Candidate candidate);
}
