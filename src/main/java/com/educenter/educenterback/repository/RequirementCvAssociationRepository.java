package com.educenter.educenterback.repository;


import com.mosofty.rh.model.RequirementCvAssociation;
import com.mosofty.rh.model.Requirements;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface RequirementCvAssociationRepository extends JpaRepository<RequirementCvAssociation, Long> {

    List<RequirementCvAssociation> findByRequirementId(Long requirementId);

    List<RequirementCvAssociation> findByCvId(Long cvId);

    void deleteByRequirementIdAndCvId(Long requirementId, Long cvId);

    @Query("SELECT rca.requirement.id " +
            "FROM RequirementCvAssociation rca " +
            "WHERE rca.cv.mailCandidate = :mailCandidate")
    List<Long> findRequirementIdsByMailCandidate(@Param("mailCandidate") String mailCandidate);
}

