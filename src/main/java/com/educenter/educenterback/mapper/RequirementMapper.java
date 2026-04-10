package com.educenter.educenterback.mapper;

import com.mosofty.rh.dto.request.RequirementRequestDto;
import com.mosofty.rh.dto.response.RequirementResponseDto;
import com.mosofty.rh.dto.response.RequirementUpdatedDto;
import com.mosofty.rh.model.Contacts;
import com.mosofty.rh.model.Requirements;
import com.mosofty.rh.repository.ContactsRepository;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class RequirementMapper {

    private final ModelMapper modelMapper;

    private final ContactsRepository contactRepository;

    public RequirementResponseDto toDto(Requirements requirement) {
        return modelMapper.map(requirement, RequirementResponseDto.class);
    }

    public Requirements updateEntityFromDto(RequirementUpdatedDto requirementDto) {
        Requirements requirement = modelMapper.map(requirementDto, Requirements.class);

        if (requirementDto.getContactId() != null) {
            Contacts contact = contactRepository.findById(requirementDto.getContactId())
                    .orElseThrow(() -> new IllegalArgumentException("Contact with ID: " + requirementDto.getContactId() + " not found."));
            requirement.setContact(contact);
        }

        return requirement;
    }
    public Requirements toEntity(RequirementRequestDto requestDto) {
        Requirements requirement = modelMapper.map(requestDto, Requirements.class);

        if (requestDto.getContactId() != null) {
            Contacts contact = contactRepository.findById(requestDto.getContactId())
                    .orElseThrow(() -> new IllegalArgumentException("Contact with ID: " + requestDto.getContactId() + " not found."));
            requirement.setContact(contact);
        }

        return requirement;
    }

}


