package com.educenter.educenterback.repository;


import com.mosofty.rh.model.RequirementUploadedCvs;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface RequirementUploadedCvsRepository extends JpaRepository<RequirementUploadedCvs, Long> {

    Optional<RequirementUploadedCvs> findByFileKey(String fileKey);

    List<RequirementUploadedCvs> findByFileKeyIn(List<String> fileKeys);

    List<RequirementUploadedCvs> findByRequirementAssociationsRequirementId(Long requirementId);
}

