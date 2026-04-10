package com.educenter.educenterback.model;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import com.mosofty.rh.enums.AssignedToType;
import com.mosofty.rh.enums.RequirementStatus;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Data
@Entity
@NoArgsConstructor
@Table(name = "requirement")
public class Requirements extends AbstractEntity {

    private String title;

    private String type;

    private String reference;

    @Column(columnDefinition = "TEXT")
    private String description;

    @Column(columnDefinition = "TEXT")
    private String requiredCriteria;

    private String tools;

    private String domains;

    private String sector;

    private String location;

    private LocalDate requirementDate;

    private LocalDate startDate;

    private BigDecimal weightedRevenueExclTax;

    private Boolean activePosition;

    private Long assignedToId;

    private AssignedToType assignedToType;

    @Enumerated(EnumType.STRING)
    private RequirementStatus requirementStatus;


    @OneToMany(cascade = CascadeType.ALL, orphanRemoval = true, mappedBy = "requirement")
    @JsonManagedReference("requirement-association")
    private List<RequirementCvAssociation> cvAssociations = new ArrayList<>();

    @ManyToOne
    private Contacts contact;
}

