package com.educenter.educenterback.model;

import lombok.Data;

import javax.persistence.Entity;

@Entity
@Data
public class Sector extends AbstractEntity {

	private String libelle;
	
}
