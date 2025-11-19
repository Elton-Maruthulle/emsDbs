package com.elton.employee_management_system.services;

import com.elton.employee_management_system.dto.EmployeeDto;

import java.util.List;

public interface EmployeeService {

    EmployeeDto createEmployee(EmployeeDto dto);
    EmployeeDto getEmployee(Long id);
    List<EmployeeDto> getAllEmployees();
    EmployeeDto updateEmployee(EmployeeDto dto,  Long id);
    void deleteEmployee(Long id);
}
