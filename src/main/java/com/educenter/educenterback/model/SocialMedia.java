package com.educenter.educenterback.model;

import lombok.Data;

import javax.persistence.Entity;

@Entity
@Data
public class SocialMedia extends AbstractEntity {

    private String platform;
    
    private String url;
}

