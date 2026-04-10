package com.educenter.educenterback.controller;

import com.mosofty.rh.dto.request.EmployeeRequestDto;
import com.mosofty.rh.model.Employee;
import com.mosofty.rh.service.EmployeeService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/employees")
public class EmployeeController {
    private final EmployeeService employeeService;

    @GetMapping("/company/{companyId}")
    public ResponseEntity<Page<Employee>> getEmployeesByCompany(
            @PathVariable Long companyId,
            @RequestParam(value = "page", defaultValue = "0") int page,
            @RequestParam(value = "size", defaultValue = "5") int size,
            @RequestParam(value = "onlyManagers", defaultValue = "false") boolean onlyManagers
    ) {
        Page<Employee> employees = employeeService.findEmployeesByCompany(companyId, onlyManagers, page, size);
        return new ResponseEntity<>(employees, HttpStatus.OK);
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<Employee> getEmployeeByUserId(@PathVariable Long userId) {
        Employee employee = employeeService.getEmployeeByUserId(userId);
        return new ResponseEntity<>(employee, HttpStatus.OK);
    }

    @GetMapping
    public ResponseEntity<List<Employee>> getAllEmployees() {
        List<Employee> employees = employeeService.getAllEmployees();
        return new ResponseEntity<>(employees, HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Employee> getEmployeeById(@PathVariable Long id) {
        Employee employee = employeeService.getEmployeeById(id);
        return new ResponseEntity<>(employee, HttpStatus.OK);
    }

    @PostMapping
    public ResponseEntity<Employee> createEmployee(@RequestBody EmployeeRequestDto employeeRequestDto) {
        Employee savedEmployee = employeeService.saveEmployee(employeeRequestDto);
        return new ResponseEntity<>(savedEmployee, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Employee> updateEmployee(@PathVariable Long id, @RequestBody EmployeeRequestDto employee) {
        Employee updateEmployee = employeeService.updateEmployee(id, employee);
        return new ResponseEntity<>(updateEmployee, HttpStatus.OK);
    }

    @PatchMapping("/{employeeId}/managers/{managerId}")
    public ResponseEntity<Employee> assignManagerToEmployee(@PathVariable Long employeeId, @PathVariable Long managerId) {
        Employee updatedEmployee = employeeService.setManagerForEmployee(employeeId, managerId);
        return new ResponseEntity<>(updatedEmployee, HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteEmployee(@PathVariable Long id) {
        employeeService.disableEmployee(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}
