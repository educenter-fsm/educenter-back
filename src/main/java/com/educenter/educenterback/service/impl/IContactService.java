package com.educenter.educenterback.service.impl;

import com.mosofty.rh.dto.request.ContactRequestDto;
import com.mosofty.rh.model.Contacts;
import org.springframework.data.domain.Page;

import java.util.List;

public interface IContactService {

    Page<Contacts> getAllContactsWithPagination(int page, int size);

    List<Contacts> getAllContacts();

    Contacts saveContact(Contacts contact);

    Contacts getContactById(Long id);

    Contacts updateContact(Long id, ContactRequestDto contactDto);

    List<Contacts> getContactByIdCompany(Long id);
}
