package com.educenter.educenterback.dto.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
@AllArgsConstructor
@NoArgsConstructor
@Data
public class UploadedCvDto {

    private Long id;

    private String fileKey;

    private LocalDateTime createdAt;

    private boolean isAssigned;

    private String uploadedBy;

    private String mailCandidate;
}
