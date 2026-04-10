package com.educenter.educenterback.mapper;

import com.mosofty.rh.dto.request.ContactRequestDto;
import com.mosofty.rh.exception.CompanyNotFoundException;
import com.mosofty.rh.model.Company;
import com.mosofty.rh.model.Contacts;
import com.mosofty.rh.repository.CompanyRepository;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class ContactMapper {

    private final ModelMapper modelMapper;
    private final CompanyRepository companyRepository;

    public ContactRequestDto toDto(Contacts contact) {
        return modelMapper.map(contact, ContactRequestDto.class);
    }

    public Contacts toEntity(ContactRequestDto contactDto) {
        Contacts contact = modelMapper.map(contactDto, Contacts.class);

        if (contactDto.getCompanyId() != null) {
            Company company = companyRepository.findById(contactDto.getCompanyId())
                    .orElseThrow(() -> new CompanyNotFoundException("Company not found with ID: " + contactDto.getCompanyId()));
            contact.setCompany(company);
        }

        return contact;
    }
}

