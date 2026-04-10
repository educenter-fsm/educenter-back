package com.educenter.educenterback.repository;

import com.mosofty.rh.model.Employee;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface EmployeeRepository extends JpaRepository<Employee, Long> {
    Page<Employee> findAllByCompanyId(Long companyId, Pageable pageable);

    List<Employee> findAllByManagerIdAndCompanyId(Long managerId, Long companyId);

    Optional<Employee> findByUserId(Long userId);
}
