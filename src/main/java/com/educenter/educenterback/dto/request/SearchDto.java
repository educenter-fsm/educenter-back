package com.educenter.educenterback.dto.request;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class SearchDto {

    private String column;

    private String value;

    private String type;

    private Boolean isJoinTable;

    private String joinTable;

    private String logicalOperator;

}
