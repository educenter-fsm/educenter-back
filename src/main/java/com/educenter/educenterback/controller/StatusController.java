package com.educenter.educenterback.controller;

import com.mosofty.rh.model.Status;
import com.mosofty.rh.service.StatusService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/status")
public class StatusController {

	private final StatusService statusService;

	@PostMapping
	public ResponseEntity<Status> addStatus(@RequestBody Status status) {
		return new ResponseEntity<>(statusService.addStatus(status), HttpStatus.CREATED);
	}

	@GetMapping
	public ResponseEntity<List<Status>> getAllStatuses() {
		return new ResponseEntity<>(statusService.getAllStatus(), HttpStatus.OK);
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<Void> deleteStatus(@PathVariable Long id) {
		statusService.deleteStatus(id);
		return new ResponseEntity<>(HttpStatus.NO_CONTENT);
	}
	@PutMapping("/{id}")
	public ResponseEntity<Status> updateStatus(@PathVariable Long id, @RequestBody Status status) {
		return ResponseEntity.ok(statusService.updateStatus(id, status));
	}
}
