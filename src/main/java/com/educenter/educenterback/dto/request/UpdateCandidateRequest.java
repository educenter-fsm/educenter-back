package com.educenter.educenterback.dto.request;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.validation.constraints.Email;
import javax.validation.constraints.NotBlank;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class UpdateCandidateRequest {
    private String civility;
    private String firstName;
    private String lastName;
    @NotBlank
    private String fullName;
    @NotBlank @Email
    private String email;
    private String phone;
    private String nationality;
    private String title;
    private String type;
    private String currentSalary;
    private String grossSalary;
    private String tjm;
    private String skills;
    private String agency;
    private String manager;
    private String hrManager;
    private String cv;
}
