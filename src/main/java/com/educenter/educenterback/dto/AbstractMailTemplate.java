package com.educenter.educenterback.dto;

import lombok.Data;

@Data
public abstract class AbstractMailTemplate {

    private String to;

    private String subject;

    private String templateType;

}