package com.educenter.educenterback.mapper;

import com.mosofty.rh.dto.request.EmployeeRequestDto;
import com.mosofty.rh.model.Employee;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface EmployeeMapper {
    Employee toEmployee(EmployeeRequestDto employeeRequestDto);
}
