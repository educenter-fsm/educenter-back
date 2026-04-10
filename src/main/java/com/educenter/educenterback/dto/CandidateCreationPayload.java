package com.educenter.educenterback.dto;

import lombok.*;

@Builder
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class CandidateCreationPayload extends AbstractMailTemplate{
    private String password;
}