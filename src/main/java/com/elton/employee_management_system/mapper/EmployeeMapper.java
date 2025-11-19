package com.elton.employee_management_system.mapper;

import com.elton.employee_management_system.dto.EmployeeDto;
import com.elton.employee_management_system.entity.Employee;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper( componentModel = "spring")
public interface EmployeeMapper {
    EmployeeDto toDto(Employee employee);
    Employee toEntity(EmployeeDto employeeDto);
}
