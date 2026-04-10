package com.educenter.educenterback.controller;

import com.mosofty.rh.dto.request.*;
import com.mosofty.rh.dto.response.RequirementAssignmentDTO;
import com.mosofty.rh.model.Candidate;
import com.mosofty.rh.model.Requirements;
import com.mosofty.rh.service.impl.ICandidateService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.List;
import java.util.Map;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/candidate")
public class CandidateController {

    private final ICandidateService candidateService;

    @GetMapping
    public ResponseEntity<Page<Candidate>> getAllCandidatesWithPagination(
            @RequestParam(value = "page", defaultValue = "0") int page,
            @RequestParam(value = "size", defaultValue = "5") int size) {
        Page<Candidate> resources = candidateService.getAllCandidatesWithPagination(page, size);
        return new ResponseEntity<>(resources, HttpStatus.OK);
    }

    @PostMapping("/register")
    public ResponseEntity<Candidate> registerCandidate(
            @Valid @RequestBody RegistrationRequest request) {
        Candidate candidate = candidateService.registerCandidate(request);
        return ResponseEntity.ok(candidate);
    }

    @PostMapping
    public ResponseEntity<Candidate> createCandidate(
            @RequestBody CreateCandidateRequest request) {
        Candidate candidate = candidateService.createCandidate(
               request
        );
        return new ResponseEntity<>(candidate, HttpStatus.CREATED);
    }

    @GetMapping("/my-requirements")
    public ResponseEntity<List<RequirementAssignmentDTO>> getMyRequirementsById(
            @RequestParam("id") Long id) {
        List<RequirementAssignmentDTO> assignments = candidateService.getRequirementsByCandidateId(id);
        return new ResponseEntity<>(assignments, HttpStatus.OK);
    }

    @PutMapping("/email/{email}/cv")
    public ResponseEntity<Candidate> updateCandidateCv(@PathVariable String email, @RequestBody Map<String, String> request) {
        Candidate updatedCandidate = candidateService.updateCandidateCv(email, request);
        return ResponseEntity.ok(updatedCandidate);
    }

    @PostMapping("/timesheet")
    public ResponseEntity<TimesheetDTO> createOrUpdateTimesheet(
            @RequestParam("candidateId") Long candidateId,
            @RequestBody CreateTimesheetRequestDTO request) {
        TimesheetDTO timesheet = candidateService.createOrUpdateTimesheet(candidateId, request);
        return new ResponseEntity<>(timesheet, HttpStatus.OK);
    }

    @GetMapping("/timesheet/{id}/summary")
    public ResponseEntity<TimesheetSummaryDTO> getTimesheetSummary(
            @PathVariable Long id) {
        TimesheetSummaryDTO summary = candidateService.getTimesheetSummary(id);
        return new ResponseEntity<>(summary, HttpStatus.OK);
    }

    @GetMapping("/timesheet/{id}/completion")
    public ResponseEntity<Double> getCompletionPercentage(
            @PathVariable Long id) {
        Double percentage = candidateService.getCompletionPercentage(id);
        return new ResponseEntity<>(percentage, HttpStatus.OK);
    }

    @GetMapping("/timesheet")
    public ResponseEntity<TimesheetDTO> loadTimesheet(
            @RequestParam Long candidateId,
            @RequestParam Integer year,
            @RequestParam Integer month) {

        TimesheetDTO timesheetDTO = candidateService.loadTimesheet(candidateId, year, month);
        return ResponseEntity.ok(timesheetDTO);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Candidate> getCandidateById(@PathVariable Long id) {
        Candidate candidate = candidateService.getCondidateById(id);
        return new ResponseEntity<>(candidate, HttpStatus.OK);
    }

    @PostMapping("/by-email")
    public ResponseEntity<Candidate> getCandidateByEmail(@RequestBody EmailCompanyRequest emailRequest) {
        Candidate candidate = candidateService.findByEmail(emailRequest.getEmail());
        return ResponseEntity.ok(candidate);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Candidate> updateCandidate(
            @PathVariable Long id,
            @Valid @RequestBody UpdateCandidateRequest request) {
        return ResponseEntity.ok(candidateService.updateCondidte(id, request));
    }
    @GetMapping("/applied-requirements")
    public ResponseEntity<?> checkCandidateApplication(
            @RequestParam String mailCandidate) {
        List<Long> hasApplied = candidateService.getRequirementCVByCandidateEmail( mailCandidate);
        return ResponseEntity.ok(hasApplied);
    }
    @PostMapping("/{timesheetId}/delete-weekend-entries")
    public ResponseEntity<String> deleteWeekendEntries(@PathVariable Long timesheetId) {
        candidateService.deleteWeekendEntries(timesheetId);
        return ResponseEntity.ok("Weekend entries deleted successfully");
    }
}
