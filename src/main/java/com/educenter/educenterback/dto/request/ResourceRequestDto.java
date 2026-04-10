package com.educenter.educenterback.dto.request;

import lombok.Data;

import javax.validation.constraints.Email;
import javax.validation.constraints.NotEmpty;
import java.time.LocalDate;

@Data
public class ResourceRequestDto {

	private String civility;

	private String lastName;

	private String firstName;

	private String title;

	private String type;

	private String manager;

	private String hrManager;

	private String agency;

	private String pole;

    @NotEmpty(message = "email should not be empty")
    @Email(message = "email not valid")
    private String email;

	private String phone;

	private String address;

	private String country;

	private String postalCode;

	private String city;

	private String socialNetworks;

	private String status;

	private String currency;

	private Double TjmHt;

	private String mobility;

	private boolean visibleToYouOnly;

	private String comments;

	private LocalDate birthDate;

	private LocalDate immediateAvailability;

	private LocalDate availability;

}
