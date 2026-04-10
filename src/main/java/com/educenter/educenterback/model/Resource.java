package com.educenter.educenterback.model;

import lombok.Data;
import lombok.EqualsAndHashCode;

import javax.persistence.Column;
import javax.persistence.Entity;
import java.time.LocalDate;

@Entity
@Data
@EqualsAndHashCode(callSuper = true)
public class Resource extends AbstractEntity {

	private String civility;

	private String lastName;

	private String firstName;

	private String title;

	@Column(nullable = false)
	private String type;

	private String manager;

	private String hrManager;

	private String agency;

	private String pole;

	private String email;

	private String phone;

	private String address;

	private String country;

	private String postalCode;

	private String city;

	private String socialNetworks;

	private Double TjmHt;

	private String status;

	private String currency;

	private String mobility;

	private boolean visibleToYouOnly;

	private String comments;

	private LocalDate birthDate;

	private LocalDate immediateAvailability;

	private LocalDate availability;

}
