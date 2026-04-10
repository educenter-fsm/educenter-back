package com.educenter.educenterback.dto.request;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.validation.constraints.Email;
import javax.validation.constraints.Min;
import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class EmployeeRequestDto {
    private String firstname;
    private String lastname;
    @NotEmpty(message = "employee email should not be empty")
    @Email(message = "email not valid")
    private String email;
    private String phone;
    private String address;
    private String title;
    private Long managerId;
    @NotNull(message = "company cannot be null")
    @Min(value = 1, message = "company id must be greater than or equal to 1")
    private Long companyId;
}
