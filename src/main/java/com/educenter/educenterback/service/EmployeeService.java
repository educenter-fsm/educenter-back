package com.educenter.educenterback.service;

import com.mosofty.rh.dto.request.EmployeeRequestDto;
import com.mosofty.rh.dto.request.UserRequestDto;
import com.mosofty.rh.dto.response.UserResponseDto;
import com.mosofty.rh.exception.EmployeeNotFoundException;
import com.mosofty.rh.exception.EmployeeServiceException;
import com.mosofty.rh.exception.InvalidHierarchyException;
import com.mosofty.rh.mapper.EmployeeMapper;
import com.mosofty.rh.model.Company;
import com.mosofty.rh.model.Employee;
import com.mosofty.rh.repository.EmployeeRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang.RandomStringUtils;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.domain.*;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.List;
import java.util.Objects;

@Service
@Slf4j
@RequiredArgsConstructor
public class EmployeeService {

    private final EmployeeRepository employeeRepository;
    private final CompanyService companyService;
    private final RestTemplate restTemplate;
    private final EmployeeMapper employeeMapper;
    @Value("${spring.hosts.crm.authentication.endpoints.register-user}")
    private String registerEndpoint;

    public Page<Employee> findEmployeesByCompany(Long companyId, boolean onlyManagers, int page, int size) {
        companyService.getCompanyById(companyId);
        Pageable pageable = PageRequest.of(page, size, Sort.by(Sort.Direction.DESC, "id"));
        Page<Employee> employeePage = employeeRepository.findAllByCompanyId(companyId, pageable);

        if (onlyManagers) {
            List<Employee> managerEmployees = employeePage
                    .getContent()
                    .stream()
                    .filter(employee -> employee.getManager() == null)
                    .toList();

            return new PageImpl<>(managerEmployees, pageable, employeePage.getTotalElements());
        }

        return employeePage;
    }

    public Employee getEmployeeByUserId(Long userId) {
        return employeeRepository.findByUserId(userId).orElseThrow(
                () -> new EmployeeNotFoundException(String.format("employee with user id : %s not found", userId)));
    }

    public List<Employee> getAllEmployees() {
        return employeeRepository.findAll();
    }

    public Employee getEmployeeById(Long id) {
        return employeeRepository.findById(id).orElseThrow(
                () -> new EmployeeNotFoundException(String.format("employee with id : %s not found", id)));
    }

    public Employee saveEmployee(EmployeeRequestDto employeeRequestDto, boolean... isDummyData) {
        Company company = companyService.getCompanyById(employeeRequestDto.getCompanyId());
        Employee employee = employeeMapper.toEmployee(employeeRequestDto);

        ResponseEntity<UserResponseDto> result = createUser(employee, isDummyData);
        if (!result.getStatusCode().is2xxSuccessful()) {
            String errorResponse = result.getBody() != null ? result.getBody().toString() : "error occurred when creating new employee";
            throw new EmployeeServiceException(errorResponse);
        }

        UserResponseDto userResponseDto = result.getBody();
        employee.setUserId(userResponseDto.getId());
        employee.setCompany(company);

        Long managerId = employeeRequestDto.getManagerId();
        if (managerId != null) {
            employee.setManager(getEmployeeById(managerId));
        }

        return employeeRepository.save(employee);
    }

    public Employee updateEmployee(Long id, EmployeeRequestDto employeeRequestDto) {
        if (!employeeRepository.existsById(id)) {
            throw new EmployeeNotFoundException(String.format("employee with id : %s not found", id));
        }

        Employee employee = employeeMapper.toEmployee(employeeRequestDto);
        employee.setId(id);

        Long managerId = employeeRequestDto.getManagerId();
        if (managerId != null) {
            employee.setManager(getEmployeeById(managerId));
        }

        Long companyId = employeeRequestDto.getCompanyId();
        if (companyId != null) {
            employee.setCompany(companyService.getCompanyById(companyId));
        }

        return employeeRepository.save(employee);
    }

    public Employee setManagerForEmployee(Long employeeId, Long managerId) {
        if (Objects.equals(employeeId, managerId)) {
            throw new InvalidHierarchyException("An employee cannot be their own manager.");
        }

        Employee employee = getEmployeeById(employeeId);
        Employee manager = getEmployeeById(managerId);
        employee.setManager(manager);

        return employeeRepository.save(employee);
    }

    public void disableEmployee(Long id) {
        Employee employee = getEmployeeById(id);
        employee.setEnabled(false);

        employeeRepository.save(employee);
    }

    private ResponseEntity<UserResponseDto> createUser(Employee employee, boolean... isDummyData) {
        try {
            String fullname = employee.getFirstname() + " " + employee.getLastname();
            String randomPassword = RandomStringUtils.random(16, true, true);

            UserRequestDto userRequest = new UserRequestDto();
            userRequest.setUsername(employee.getEmail());
            userRequest.setFullName(fullname);

            if (isDummyData[0]) {
                userRequest.setPassword("123");
                userRequest.setRePassword("123");
            } else {
                userRequest.setPassword(randomPassword);
                userRequest.setRePassword(randomPassword);
            }

            return restTemplate.postForEntity(
                    registerEndpoint,
                    userRequest,
                    UserResponseDto.class
            );
        } catch (Exception e) {
            log.error(e.getMessage());
            throw new EmployeeServiceException(e.getMessage());
        }
    }
}
