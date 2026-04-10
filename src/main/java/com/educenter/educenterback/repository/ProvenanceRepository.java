package com.educenter.educenterback.repository;

import com.mosofty.rh.model.Provenance;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProvenanceRepository extends JpaRepository<Provenance, Long> {

	boolean existsByLibelleIgnoreCase(String libelle);

	boolean existsByLibelleIgnoreCaseAndIdNot(String libelle, Long id);

    boolean existsByLibelle(String label);
}
