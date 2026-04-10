package com.educenter.educenterback.mapper;

import com.mosofty.rh.dto.request.CompanyDto;
import com.mosofty.rh.dto.request.CompanyRequestDto;
import com.mosofty.rh.exception.ProvenanceNotFoundException;
import com.mosofty.rh.exception.SectorNotFoundException;
import com.mosofty.rh.exception.StatusNotFoundException;
import com.mosofty.rh.model.*;
import com.mosofty.rh.repository.ProvenanceRepository;
import com.mosofty.rh.repository.SectorRepository;
import com.mosofty.rh.repository.StatusRepository;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

import java.util.stream.Collectors;

@Component
@RequiredArgsConstructor
public class CompanyMapper {

	private final ModelMapper modelMapper;
	private final StatusRepository statusRepository;
	private final ProvenanceRepository provenanceRepository;
	private final SectorRepository sectorRepository;

	public CompanyDto toDto(Company company) {
		return modelMapper.map(company, CompanyDto.class);
	}

	public Company toEntity(CompanyRequestDto companyDto) {
		Company company = modelMapper.map(companyDto, Company.class);

		if (companyDto.getStatusId() != null) {
			Status status = statusRepository.findById(companyDto.getStatusId())
					.orElseThrow(() -> new StatusNotFoundException("Status not found with ID: " + companyDto.getStatusId()));
			company.setStatus(status);
		}

		if (companyDto.getProvenanceId() != null) {
			Provenance provenance = provenanceRepository.findById(companyDto.getProvenanceId())
					.orElseThrow(() -> new ProvenanceNotFoundException("Provenance not found with ID: " + companyDto.getProvenanceId()));
			company.setProvenance(provenance);
		}

		if (companyDto.getSectorId() != null) {
			Sector sector = sectorRepository.findById(companyDto.getSectorId())
					.orElseThrow(() -> new SectorNotFoundException("Sector not found with ID: " + companyDto.getSectorId()));
			company.setSector(sector);
		}
		if (companyDto.getSocialMedia() != null) {
			company.setSocialMedia(companyDto.getSocialMedia().stream()
					.map(mediaDto -> {
						SocialMedia media = new SocialMedia();
						media.setPlatform(mediaDto.getPlatform());
						media.setUrl(mediaDto.getUrl());
						return media;
					})
					.collect(Collectors.toList()));
		}

		return company;
	}
}
