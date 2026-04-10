package com.educenter.educenterback.dto.request;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;
import java.util.List;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class CompanyRequestDto {

	@NotNull
	@NotEmpty(message = "company name should not be empty")
	private String name;

	private String email;

	private String effectif;

	private String sector;

	private String responsibleManager;

	private String phone;

	private String address;

	private String city;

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

	private String country;

	private List<SocialMediaDto> socialMedia;

	@NotNull(message = "Provenance ID should not be null")
	private Long provenanceId;

	@NotNull(message = "Status ID should not be null")
	private Long statusId;

	@NotNull(message = "Sector ID should not be null")
	private Long sectorId;
}
