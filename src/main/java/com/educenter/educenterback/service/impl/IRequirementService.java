package com.educenter.educenterback.service.impl;

import com.mosofty.rh.dto.request.RequirementRequestDto;
import com.mosofty.rh.dto.response.RequirementResponseDto;
import com.mosofty.rh.dto.response.RequirementUpdatedDto;
import com.mosofty.rh.dto.response.UploadedCvDto;
import com.mosofty.rh.model.RequirementAssignment;
import com.mosofty.rh.model.Requirements;
import org.springframework.data.domain.Page;

import javax.validation.Valid;
import java.util.List;

public interface IRequirementService {

    Page<Requirements> getAllRequirementsWithPagination(int page, int size);

    List<Requirements> getAllRequirements();

    RequirementResponseDto addRequirement(@Valid RequirementRequestDto requestDto);

    Requirements getRequirementById(Long id);

    Requirements updateRequirement(Long id, RequirementUpdatedDto requirementResponseDto);

    List<UploadedCvDto> getUploadedCvsByRequirementId(Long id);

    List<Requirements> addCvsToMultipleRequirements(List<Long> requirementIds, List<String> cvKeys, String uploadedBy,String mailCandidate);

    RequirementAssignment assignRequirementToCandidate(Long id, String assignedToEmail);
}
