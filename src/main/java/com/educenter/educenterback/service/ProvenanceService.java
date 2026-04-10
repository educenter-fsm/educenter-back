package com.educenter.educenterback.service;

import com.mosofty.rh.exception.ProvenanceAlreadyExistException;
import com.mosofty.rh.exception.ProvenanceNotFoundException;
import com.mosofty.rh.model.Provenance;
import com.mosofty.rh.repository.ProvenanceRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProvenanceService {

	private final ProvenanceRepository provenanceRepository;

	public Provenance addProvenance(Provenance provenance) {
		if (provenanceRepository.existsByLibelleIgnoreCase(provenance.getLibelle())) {
			throw new ProvenanceAlreadyExistException("The provenance label already exists");
		}
		return provenanceRepository.save(provenance);
	}

	public List<Provenance> getAllProvenances() {
		return provenanceRepository.findAll();
	}

	public void deleteProvenance(Long id) {
		if (!provenanceRepository.existsById(id)) {
			throw new ProvenanceNotFoundException("The provenance with ID " + id + " does not exist");
		}
		provenanceRepository.deleteById(id);
	}

	public Provenance updateProvenance(Long id, Provenance provenance) {
		if (provenanceRepository.existsByLibelleIgnoreCaseAndIdNot(provenance.getLibelle(), id)) {
			throw new ProvenanceAlreadyExistException("The provenance label already exists");
		}

		Provenance existingProvenance = provenanceRepository.findById(id)
			.orElseThrow(() -> new ProvenanceNotFoundException("Provenance not found"));

		existingProvenance.setLibelle(provenance.getLibelle());

		return provenanceRepository.save(existingProvenance);
	}

}
