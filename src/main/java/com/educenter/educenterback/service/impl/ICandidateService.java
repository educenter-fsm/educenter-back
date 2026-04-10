package com.educenter.educenterback.service.impl;

import com.mosofty.rh.dto.request.*;
import com.mosofty.rh.dto.response.RequirementAssignmentDTO;
import com.mosofty.rh.model.Candidate;
import com.mosofty.rh.model.Requirements;
import org.springframework.data.domain.Page;

import javax.validation.Valid;
import java.util.List;
import java.util.Map;

public interface ICandidateService {


    Page<Candidate> getAllCandidatesWithPagination(int page, int size);

    Candidate createCandidate(CreateCandidateRequest request);

    List<RequirementAssignmentDTO> getRequirementsByCandidateEmail(String email);

    TimesheetSummaryDTO getTimesheetSummary(Long id);

    Double getCompletionPercentage(Long id);

    TimesheetDTO createOrUpdateTimesheet(Long candidateId, CreateTimesheetRequestDTO request);

    TimesheetDTO loadTimesheet(Long candidateId, Integer year, Integer month);

    Candidate registerCandidate(@Valid RegistrationRequest request);

    Candidate getCondidateById(Long id);

    Candidate updateCondidte(Long id, UpdateCandidateRequest updateCandidateRequest);

    Candidate findByEmail(String email);

    List<RequirementAssignmentDTO> getRequirementsByCandidateId(Long id);

    Candidate updateCandidateCv(String email, Map<String, String> request);

    List<Long> getRequirementCVByCandidateEmail(String mailCandidate);

    void deleteWeekendEntries(Long timesheetId) ;
}
