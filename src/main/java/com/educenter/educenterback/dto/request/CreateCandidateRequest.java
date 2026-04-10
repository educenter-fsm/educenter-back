package com.educenter.educenterback.dto.request;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CreateCandidateRequest {

    private String cvKey;

    private String tjm;

    private String currentSalary;

    private String email;
}
