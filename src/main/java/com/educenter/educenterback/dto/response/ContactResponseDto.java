package com.educenter.educenterback.dto.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.validation.constraints.Email;
import javax.validation.constraints.NotEmpty;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class ContactResponseDto {

	private Long id;

	private String lastName;

	private String firstName;

	private String postalCode;

	private String city;

	private String country;

	private String phone;

	private String technicalScope;

	private String tools;

	private String domain;

	private String function;

	private String service;

	private String type;

	@NotEmpty(message = "email should not be empty")
	@Email(message = "email not valid")
	private String email;

	private Long companyId;

}
