package com.educenter.educenterback.model;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import javax.persistence.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table
@AllArgsConstructor
@NoArgsConstructor
@Data
public class RequirementUploadedCvs {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "file_key", nullable = false)
    private String fileKey;

    @OneToMany(cascade = CascadeType.ALL, mappedBy = "cv", orphanRemoval = true)
    @JsonManagedReference("cv-association")
    private List<RequirementCvAssociation> requirementAssociations = new ArrayList<>();

    @Column(nullable = false, updatable = false)
    @CreationTimestamp
    private LocalDateTime createdAt;

    @Column
    @UpdateTimestamp
    private LocalDateTime updatedAt;

    @Column(name = "uploaded_by", nullable = false)
    private String uploadedBy;

    @Column(name="mail_candidate",nullable = false)
    private String mailCandidate;
}

