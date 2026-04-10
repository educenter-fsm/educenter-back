package com.educenter.educenterback.service;

import com.mosofty.rh.dto.request.ContactRequestDto;
import com.mosofty.rh.exception.ContactAlreadyExistException;
import com.mosofty.rh.exception.ContactNotFoundException;
import com.mosofty.rh.exception.EmailContactAlreadyExistsException;
import com.mosofty.rh.mapper.ContactMapper;
import com.mosofty.rh.model.Contacts;
import com.mosofty.rh.repository.ContactsRepository;
import com.mosofty.rh.service.impl.IContactService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ContactsService implements IContactService {

    private final ContactsRepository contactRepository;

    private final ContactMapper contactMapper;

    public Contacts saveContact(Contacts contact) {
        if (contactRepository.existsByEmailIgnoreCase(contact.getEmail()))
            throw new ContactAlreadyExistException("email already exists");
        return contactRepository.save(contact);
    }

    @Override
    public Page<Contacts> getAllContactsWithPagination(int page, int size) {
        PageRequest pageRequest = PageRequest.of(page, size, Sort.by(Sort.Direction.DESC, "id"));
        return contactRepository.findAll(pageRequest);
    }


    @Override
    public List<Contacts> getAllContacts() {
        return contactRepository.findAll();
    }

    @Override
    public Contacts getContactById(Long id) {
        return contactRepository.findById(id)
                .orElseThrow(() -> new ContactNotFoundException("Contact with ID " + id + " not found"));
    }

    @Override
    public Contacts updateContact(Long id, ContactRequestDto contactDto) {
        Contacts existingContact = contactRepository.findById(id)
                .orElseThrow(() -> new ContactNotFoundException("Contact with id: " + id + " not found"));

        if (!existingContact.getEmail().equals(contactDto.getEmail()) && contactRepository.existsByEmail(contactDto.getEmail())) {
            throw new EmailContactAlreadyExistsException("Email already exists: " + contactDto.getEmail());
        }
        Contacts contact = contactMapper.toEntity(contactDto);
        contact.setId(id);
        return contactRepository.save(contact);
    }

    @Override
    public List<Contacts> getContactByIdCompany(Long id) {
        return contactRepository.findByCompanyId(id);

    }
}









