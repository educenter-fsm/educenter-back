package com.educenter.educenterback.model;

import lombok.Data;
import lombok.EqualsAndHashCode;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.ManyToOne;

@Entity
@Data
@EqualsAndHashCode(callSuper = true)
public class Employee extends AbstractEntity {

    @Column(nullable = false)
    private String firstname;

    private String lastname;

    @Column(nullable = false, unique = true)
    private String email;

    private String phone;

    private String address;

    private String title;

    private String department;

    private Long userId;

    @ManyToOne
    private Employee manager;

    @ManyToOne
    private Company company;
}
