package com.educenter.educenterback.controller;

import com.mosofty.rh.dto.request.ContactRequestDto;
import com.mosofty.rh.mapper.ContactMapper;
import com.mosofty.rh.model.Contacts;
import com.mosofty.rh.service.impl.IContactService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/contacts")
public class ContactsController {

    private final IContactService iContactService;

    private final ContactMapper contactMapper;

    @PostMapping
    public ResponseEntity<Contacts> saveContact(@RequestBody ContactRequestDto contactDTO) {
        Contacts contact = contactMapper.toEntity(contactDTO);
        Contacts savedContact = iContactService.saveContact(contact);
        return new ResponseEntity<>(savedContact, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<?> getAllCompaniesWithPagination(
            @RequestParam(value = "page", required = false) Integer page,
            @RequestParam(value = "size", required = false) Integer size) {

        if (page == null || size == null) {
            return ResponseEntity.ok(iContactService.getAllContacts());
        }
        Page<Contacts> contacts = iContactService.getAllContactsWithPagination(page, size);
        return ResponseEntity.ok(contacts);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Contacts> getContactById(@PathVariable Long id) {
        Contacts contact = iContactService.getContactById(id);
        return ResponseEntity.ok(contact);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Contacts> updateContact(@PathVariable Long id, @RequestBody ContactRequestDto contactDto) {
        Contacts updatedContact = iContactService.updateContact(id, contactDto);
        return new ResponseEntity<>(updatedContact, HttpStatus.OK);
    }
    @GetMapping("/company/{id}")
    public ResponseEntity<List<ContactRequestDto>> getContactsByCompanyId(@PathVariable Long id) {
        List<Contacts> contacts = iContactService.getContactByIdCompany(id);
        List<ContactRequestDto> contactDtos = contacts.stream()
                .map(contactMapper::toDto)
                .toList();
        return ResponseEntity.ok(contactDtos);
    }

}
