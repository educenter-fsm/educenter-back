package com.educenter.educenterback.dto.request;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class BulkCvUploadRequest {

    private List<Long> requirementIds;

    private List<String> cvKeys;

    private String uploadedBy;

    private String emailCandidate;

}
