package com.educenter.educenterback.service;

import com.mosofty.rh.exception.StatusAlreadyExistException;
import com.mosofty.rh.exception.StatusNotFoundException;
import com.mosofty.rh.model.Status;
import com.mosofty.rh.repository.StatusRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class StatusService {

	private final StatusRepository statusRepository;

	public Status addStatus(Status status) {
		if (statusRepository.existsByLibelleIgnoreCase(status.getLibelle())) {
			throw new StatusAlreadyExistException("The status label already exists");
		}
		return statusRepository.save(status);
	}

	public List<Status> getAllStatus() {
		return statusRepository.findAll();

	}

	public void deleteStatus(Long id) {
		if (!statusRepository.existsById(id)) {
			throw new StatusNotFoundException("The status with ID " + id + " does not exist");
		}
		statusRepository.deleteById(id);
	}

	public Status updateStatus(Long id, Status status) {
		if (statusRepository.existsByLibelleIgnoreCaseAndIdNot(status.getLibelle(), id)) {
			throw new StatusAlreadyExistException("The status label already exists");
		}

		Status existingStatus = statusRepository.findById(id)
			.orElseThrow(() -> new StatusNotFoundException("Status not found"));

		existingStatus.setLibelle(status.getLibelle());
		existingStatus.setColor(status.getColor());

		return statusRepository.save(existingStatus);
	}

}
