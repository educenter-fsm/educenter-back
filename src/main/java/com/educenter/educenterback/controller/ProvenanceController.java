package com.educenter.educenterback.controller;

import com.mosofty.rh.model.Provenance;
import com.mosofty.rh.service.ProvenanceService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/provenances")
public class ProvenanceController {

	private final ProvenanceService provenanceService;

	@PostMapping
	public ResponseEntity<Provenance> addProvenance(@RequestBody Provenance provenance) {
		return new ResponseEntity<>(provenanceService.addProvenance(provenance), HttpStatus.CREATED);
	}

	@GetMapping
	public ResponseEntity<List<Provenance>> getAllProvenances() {
		return new ResponseEntity<>(provenanceService.getAllProvenances(), HttpStatus.OK);
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<Void> deleteProvenance(@PathVariable Long id) {
		provenanceService.deleteProvenance(id);
		return new ResponseEntity<>(HttpStatus.NO_CONTENT);
	}

	@PutMapping("/{id}")
	public ResponseEntity<Provenance> updateProvenance(@PathVariable Long id, @RequestBody Provenance provenance) {
		return ResponseEntity.ok(provenanceService.updateProvenance(id, provenance));
	}

}
