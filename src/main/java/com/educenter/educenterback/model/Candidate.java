package com.educenter.educenterback.model;

import lombok.Data;
import lombok.EqualsAndHashCode;

import javax.persistence.Entity;

@Entity
@Data
@EqualsAndHashCode(callSuper = true)
public class Candidate extends AbstractEntity {

	private String civility;

	private String lastName;

	private String firstName;

	private String fullName;

	private String title;

	private String type;

	private String manager;

	private String hrManager;

	private String nationality;

	private String currentSalary;

	private String grossSalary;

	private String skills;

	private String agency;

	private String email;

	private String phone;

	private String status;

	private String tjm;

	private String cv;

}