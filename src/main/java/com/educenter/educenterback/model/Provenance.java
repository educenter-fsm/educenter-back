package com.educenter.educenterback.model;

import lombok.Data;

import javax.persistence.Entity;

@Entity
@Data
public class Provenance extends AbstractEntity {

	private String libelle;

}
