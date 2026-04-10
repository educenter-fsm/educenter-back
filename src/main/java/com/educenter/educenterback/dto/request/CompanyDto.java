package com.educenter.educenterback.dto.request;

import com.mosofty.rh.model.Provenance;
import com.mosofty.rh.model.Sector;
import com.mosofty.rh.model.Status;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CompanyDto {

    private Long id;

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

    private List<SocialMediaDto> socialMedia;

    private Provenance provenance;

    private Status status;

    private Sector sector;
}
