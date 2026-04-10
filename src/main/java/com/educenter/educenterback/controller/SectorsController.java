package com.educenter.educenterback.controller;

import com.mosofty.rh.model.Sector;
import com.mosofty.rh.service.SectorService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/sectors")
public class SectorsController {

	private final SectorService sectorService;

	@PostMapping
	public ResponseEntity<Sector> addSector(@RequestBody Sector sector) {
		return new ResponseEntity<>(sectorService.addSector(sector), HttpStatus.CREATED);
	}

	@GetMapping
	public ResponseEntity<List<Sector>> getAllSectors() {
		return new ResponseEntity<>(sectorService.getAllSectors(), HttpStatus.OK);
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<Void> deleteSector(@PathVariable Long id) {
		sectorService.deleteSector(id);
		return new ResponseEntity<>(HttpStatus.NO_CONTENT);
	}

	@PutMapping("/{id}")
	public ResponseEntity<Sector> updateSector(@PathVariable Long id, @RequestBody Sector sector) {
		return ResponseEntity.ok(sectorService.updateSector(id, sector));
	}
}
