package com.educenter.educenterback.model;

import lombok.Data;

import javax.persistence.Entity;

@Entity
@Data
public class Status extends AbstractEntity {

	private String color;

	private String libelle;

	
}
