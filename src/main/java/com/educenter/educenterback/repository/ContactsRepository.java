package com.educenter.educenterback.repository;

import com.mosofty.rh.model.Contacts;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;


@Repository
public interface ContactsRepository extends JpaRepository<Contacts, Long> {

    boolean existsByEmailIgnoreCase(String email);

    boolean existsByEmail(String email);

    @Query("SELECT c FROM Contacts c WHERE c.company.id = :companyId")
    List<Contacts> findByCompanyId(@Param("companyId") Long companyId);
}
