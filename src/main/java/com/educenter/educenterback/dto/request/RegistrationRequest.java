package com.educenter.educenterback.dto.request;


import lombok.Data;

import javax.validation.constraints.Email;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Size;

@Data
public class RegistrationRequest {

    private String fullName;

    private String email;

    private String password;

    private String confirmPassword;

    private String roleType;
}
