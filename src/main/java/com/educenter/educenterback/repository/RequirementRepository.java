package com.educenter.educenterback.repository;


import com.mosofty.rh.model.Requirements;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RequirementRepository extends JpaRepository<Requirements, Long> {
}

