package com.educenter.educenterback.repository;

import com.mosofty.rh.model.Status;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface StatusRepository extends JpaRepository<Status, Long> {

	boolean existsByLibelleIgnoreCase(String libelle);
	boolean existsByLibelleIgnoreCaseAndIdNot(String libelle, Long id);

}
