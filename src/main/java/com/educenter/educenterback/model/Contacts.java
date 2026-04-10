package com.educenter.educenterback.model;

import lombok.Data;
import lombok.EqualsAndHashCode;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.ManyToOne;
import javax.validation.constraints.Email;

@Entity
@Data
@EqualsAndHashCode(callSuper = true)

public class Contacts extends AbstractEntity {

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

    @Column(nullable = false, unique = true)
    @Email(message = "email not valid")
    private String email;

    @ManyToOne
    private Company company;


}