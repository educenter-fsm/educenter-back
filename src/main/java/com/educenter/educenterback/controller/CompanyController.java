package com.educenter.educenterback.controller;

import com.mosofty.rh.dto.request.*;
import com.mosofty.rh.model.Company;
import com.mosofty.rh.service.CompanyService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.inject.Inject;
import javax.validation.Valid;
import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/companies")
public class CompanyController {
    @Autowired
    private final CompanyService companyService;

    @GetMapping
    public ResponseEntity<List<Company>> getAllCompanies() {
        List<Company> companies = companyService.getAllCompanies();
        return new ResponseEntity<>(companies, HttpStatus.OK);
    }

    @GetMapping("with-pagination")
    public ResponseEntity<Page<Company>> getAllCompaniesWithPagination(
            @RequestParam(value = "page", defaultValue = "0") int page,
            @RequestParam(value = "size", defaultValue = "5") int size) {
        Page<Company> companies = companyService.getAllCompaniesWithPagination(page, size);
        return new ResponseEntity<>(companies, HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Company> getCompanyById(@PathVariable Long id) {
        Company company = companyService.getCompanyById(id);
        return new ResponseEntity<>(company, HttpStatus.OK);
    }

    @PostMapping
    public ResponseEntity<Company> createCompany(@RequestBody CompanyRequestDto company) {
        Company savedCompany = companyService.saveCompany(company);
        return new ResponseEntity<>(savedCompany, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Company> updateCompany(@PathVariable Long id, @RequestBody CompanyRequestDto company) {
        Company updatedCompany = companyService.updateCompany(id, company);
        return new ResponseEntity<>(updatedCompany, HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCompany(@PathVariable Long id) {
        companyService.disableCompany(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

    @PostMapping("/search")
    public ResponseEntity<Page<CompanyDto>> searchCompanies(
            @RequestBody SearchRequest request,
            @RequestParam(value = "page", defaultValue = "0") int page,
            @RequestParam(value = "size", defaultValue = "5") int size) {
        Page<CompanyDto> result = companyService.searchCompanies(request, page, size);
        return ResponseEntity.status(HttpStatus.OK).body(result);
    }

    @PostMapping("/by-email")
    public ResponseEntity<Company> getCompanyByEmail(@RequestBody EmailCompanyRequest emailRequest) {
        Company company = companyService.findByEmail(emailRequest.getEmail());
        return ResponseEntity.ok(company);
    }

    @PostMapping("/register")
    public ResponseEntity<Company> registerCompany(
            @Valid @RequestBody RegistrationRequest request) {
        Company company = companyService.registerCompany(request);
        return ResponseEntity.ok(company);
    }

}
