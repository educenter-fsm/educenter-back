package com.educenter.educenterback.controller;


import com.mosofty.rh.dto.request.AssignmentRequest;
import com.mosofty.rh.dto.request.BulkCvUploadRequest;
import com.mosofty.rh.dto.request.RequirementRequestDto;
import com.mosofty.rh.dto.response.RequirementResponseDto;
import com.mosofty.rh.dto.response.RequirementUpdatedDto;
import com.mosofty.rh.dto.response.UploadedCvDto;
import com.mosofty.rh.model.RequirementAssignment;
import com.mosofty.rh.model.Requirements;
import com.mosofty.rh.service.impl.IRequirementService;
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
@RequestMapping("/api/v1/requirements")
public class RequirementController {

    private final IRequirementService iRequirementService;

    @GetMapping
    public ResponseEntity<?> getAllRequirements(
            @RequestParam(value = "page", required = false) Integer page,
            @RequestParam(value = "size", required = false) Integer size) {

        if (page == null || size == null) {
            return ResponseEntity.ok(iRequirementService.getAllRequirements());
        }
        Page<Requirements> resources = iRequirementService.getAllRequirementsWithPagination(page, size);
        return ResponseEntity.ok(resources);
    }

    @PostMapping
    public ResponseEntity<?> addRequirement(@RequestBody @Valid RequirementRequestDto requestDto) {
        try {
            RequirementResponseDto responseDto = iRequirementService.addRequirement(requestDto);
            return ResponseEntity.status(HttpStatus.CREATED).body(responseDto);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        }
    }


    @GetMapping("/{id}")
    public ResponseEntity<Requirements> getRequirementById(@PathVariable Long id) {
        Requirements requirements = iRequirementService.getRequirementById(id);
        return ResponseEntity.ok(requirements);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Requirements> updateRequirement(@PathVariable Long id, @RequestBody RequirementUpdatedDto requirementResponseDto) {
        Requirements updatedRequirement = iRequirementService.updateRequirement(id, requirementResponseDto);
        return ResponseEntity.ok(updatedRequirement);
    }

    @PostMapping("/bulk/cvs")
    public ResponseEntity<List<Requirements>> addCvsToMultipleRequirements(
            @RequestBody BulkCvUploadRequest request) {
        List<Requirements> updatedRequirements = iRequirementService.addCvsToMultipleRequirements(
                request.getRequirementIds(), request.getCvKeys(), request.getUploadedBy(),request.getEmailCandidate());
        return ResponseEntity.ok(updatedRequirements);
    }

    @GetMapping("/{id}/cvs")
    public ResponseEntity<List<UploadedCvDto>> getUploadedCvsByRequirementId(@PathVariable Long id) {
        List<UploadedCvDto> uploadedCvs = iRequirementService.getUploadedCvsByRequirementId(id);
        return ResponseEntity.ok(uploadedCvs);
    }

    @PostMapping("/{id}/assign")
    public ResponseEntity<RequirementAssignment> assignRequirementToCandidate(
            @PathVariable Long id,
            @RequestBody AssignmentRequest assignmentRequest) {
        RequirementAssignment assignment = iRequirementService.assignRequirementToCandidate(
                id, assignmentRequest.getAssignedToEmail());
        return ResponseEntity.ok(assignment);
    }
}


