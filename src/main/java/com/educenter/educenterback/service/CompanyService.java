package com.educenter.educenterback.service;

import com.mosofty.rh.dto.request.*;
import com.mosofty.rh.emitter.EventEmitter;
import com.mosofty.rh.exception.CompanyNotFoundException;
import com.mosofty.rh.mapper.CompanyMapper;
import com.mosofty.rh.model.Company;
import com.mosofty.rh.repository.CandidateRepository;
import com.mosofty.rh.repository.CompanyRepository;
import com.mosofty.rh.specificationSearch.FiltersSpecification;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import javax.transaction.Transactional;
import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class CompanyService {

    private final CompanyRepository companyRepository;

    private final CompanyMapper companyMapper;

    private final FiltersSpecification<Company> filtersSpecification;

    private final CandidateRepository candidateRepository;

    private final EventEmitter eventEmitter;

    @Value("${spring.kafka.topic.user-creation}")
    private String userCreationTopic;

    public List<Company> getAllCompanies() {
        return companyRepository.findAll();
    }

    public Page<Company> getAllCompaniesWithPagination(int page, int size) {
        PageRequest pageRequest = PageRequest.of(page, size, Sort.by(Sort.Direction.DESC, "id"));
        return companyRepository.findAll(pageRequest);
    }

    public Company getCompanyById(Long id) {
        return companyRepository.findById(id).orElseThrow(
                () -> new CompanyNotFoundException(String.format("company with id : %s not found", id)));
    }

    public Company saveCompany(CompanyRequestDto companyRequestDto) {
        Company company = companyMapper.toEntity(companyRequestDto);
        return companyRepository.save(company);
    }

    public Company updateCompany(Long id, CompanyRequestDto companyRequestDto) {
        if (!companyRepository.existsById(id)) {
            throw new CompanyNotFoundException(String.format("company with id : %s not found", id));
        }
        Company company = companyMapper.toEntity(companyRequestDto);
        company.setId(id);
        company.setEnabled(true);

        return companyRepository.save(company);
    }

    public void disableCompany(Long id) {
        Company company = getCompanyById(id);
        company.setEnabled(false);

        companyRepository.save(company);
    }


    public Page<CompanyDto> searchCompanies(SearchRequest request, int page, int size) {
        if (page < 0 || size <= 0) {
            throw new IllegalArgumentException("Page et size doivent être positifs, size doit être supérieur à 0");
        }

        List<SearchDto> searchDtos = filtersSpecification.fillSearchDtoList(Company.class, request);
        Specification<Company> searchSpecification = filtersSpecification.getSearchSpecification(searchDtos, Company.class);

        PageRequest pageRequest = PageRequest.of(page, size, Sort.by(Sort.Direction.DESC, "id"));
        Page<Company> companyPage = companyRepository.findAll(searchSpecification, pageRequest);
        return companyPage.map(companyMapper::toDto);
    }

    public Company createCompany(String email) {
        if (companyRepository.findByEmail(email).isPresent()) {
            throw new RuntimeException("Company with this email already exists");
        }

        Company company = new Company();
        company.setEmail(email);
        company.setEnabled(false);

        return companyRepository.save(company);
    }

    public Company findByEmail(String email) {
        return companyRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Company not found for email: " + email));
    }

    @Transactional
    public Company registerCompany(RegistrationRequest request) {

        if (!request.getPassword().equals(request.getConfirmPassword())) {
            throw new IllegalArgumentException("Les mots de passe ne correspondent pas.");
        }
        if (companyRepository.findByEmail(request.getEmail()).isPresent()) {
            throw new IllegalArgumentException("Une entreprise avec cet email existe déjà : " + request.getEmail());
        }
        if (candidateRepository.findByEmail(request.getEmail()).isPresent()) {
            throw new IllegalArgumentException("Un candidat avec cet email existe déjà : " + request.getEmail());
        }

        Company company = new Company();
        company.setEmail(request.getEmail());

        Company savedCompany = companyRepository.save(company);

        UserCreationMessage userMessage = new UserCreationMessage(
                savedCompany.getId(),
                request.getEmail(),
                request.getPassword(),
                request.getFullName(),
                request.getRoleType()
        );

        eventEmitter.sendEvent(userMessage, userCreationTopic);
        log.info("Message de création d'utilisateur envoyé au topic {} pour l'email : {}", userCreationTopic, request.getEmail());

        return savedCompany;
    }
}