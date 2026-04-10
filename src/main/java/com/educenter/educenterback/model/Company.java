package com.educenter.educenterback.model;

import lombok.Data;
import lombok.EqualsAndHashCode;

import javax.persistence.*;
import java.util.List;

@Entity
@Data
@EqualsAndHashCode(callSuper = true)
public class Company extends AbstractEntity {

    private String name;

    private String email;

    private String effectif;

    private String responsibleManager;

    private String phone;

    private String address;

    private String city;

    private String country;

    private String zipCode;

    private String website;

    private String legalStatus;

    private String siren;

    private String vatic;

    private String apeCode;

    private String siret;

    private String rcs;

    private String accountNumber;

    private String bic;

    private String rib;

    private String iban;

    private String additionalInformation;

    private String pole;

    private String supplierNumber;

    @OneToMany(cascade = CascadeType.ALL, orphanRemoval = true)
    @JoinColumn(name = "company_id")
    private List<SocialMedia> socialMedia;

    @ManyToOne
    @JoinColumn(name = "provenance_id")
    private Provenance provenance;

    @ManyToOne
    @JoinColumn(name = "status_id")
    private Status status;

    @ManyToOne
    @JoinColumn(name = "sector_id")
    private Sector sector;
}
