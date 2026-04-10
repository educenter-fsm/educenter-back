package com.educenter.educenterback.dto.request;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserCreationMessage {

    private Long userId;

    private String email;

    private String password;

    private String fullName;

    private String accountType;
}
