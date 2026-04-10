package com.educenter.educenterback.service;

import com.mosofty.rh.exception.SectorAlreadyExistException;
import com.mosofty.rh.exception.SectorNotFoundException;
import com.mosofty.rh.model.Sector;
import com.mosofty.rh.repository.SectorRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class SectorService {

	private final SectorRepository sectorRepository;

	public Sector addSector(Sector sector) {
		if (sectorRepository.existsByLibelleIgnoreCase(sector.getLibelle())) {
			throw new SectorAlreadyExistException("The sector label already exists");
		}
		return sectorRepository.save(sector);
	}

	public List<Sector> getAllSectors() {
		return sectorRepository.findAll();
	}

	public void deleteSector(Long id) {
		if (!sectorRepository.existsById(id)) {
			throw new SectorNotFoundException("The sector with ID " + id + " does not exist");
		}
		sectorRepository.deleteById(id);
	}

	public Sector updateSector(Long id, Sector sector) {
		if (sectorRepository.existsByLibelleIgnoreCaseAndIdNot(sector.getLibelle(), id)) {
			throw new SectorAlreadyExistException("The sector label already exists");
		}

		Sector existingSector = sectorRepository.findById(id)
				.orElseThrow(() -> new SectorNotFoundException("Sector not found"));

		existingSector.setLibelle(sector.getLibelle());

		return sectorRepository.save(existingSector);
	}
}
