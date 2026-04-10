package com.educenter.educenterback.dto.request;


import lombok.Data;

@Data
public class CandidateRegistrationRequest {

    private String fullName;

    private String email;

    private String password;

    private String confirmPassword;

}
