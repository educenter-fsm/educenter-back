package com.educenter.educenterback.mapper;

import com.mosofty.rh.dto.request.CreateCandidateRequest;
import com.mosofty.rh.dto.request.RegistrationRequest;
import com.mosofty.rh.dto.request.UpdateCandidateRequest;
import com.mosofty.rh.model.Candidate;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

@Component
public class CandidateMapper {

    private final ModelMapper modelMapper = new ModelMapper();

    public Candidate toEntity(RegistrationRequest registrationRequest) {
        return modelMapper.map(registrationRequest, Candidate.class);
    }

    public Candidate toEntity(UpdateCandidateRequest updateRequest) {
        return modelMapper.map(updateRequest, Candidate.class);
    }

    public Candidate toEntity(CreateCandidateRequest createRequest) {
        return modelMapper.map(createRequest, Candidate.class);
    }
}