package com.elton.employee_management_system.services.impl;

import com.elton.employee_management_system.dto.EmployeeDto;
import com.elton.employee_management_system.entity.Employee;
import com.elton.employee_management_system.exception.ResourceNotFoundException;
import com.elton.employee_management_system.mapper.EmployeeMapper;
import com.elton.employee_management_system.repository.EmployeeRepository;
import com.elton.employee_management_system.services.EmployeeService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class EmployeeServiceImpl implements EmployeeService {

    private final EmployeeRepository repo;
    private final EmployeeMapper mapper;

    @Override
    public EmployeeDto createEmployee(EmployeeDto dto) {
        Employee employee = mapper.toEntity(dto);
        Employee saved = repo.save(employee);
        return mapper.toDto(saved);
    }

    @Override
    public EmployeeDto getEmployee(Long id) {
        Employee employee = repo.findById(id).orElseThrow(() -> new ResourceNotFoundException("Employee Not Found"));
        return mapper.toDto(employee);
    }

    @Override
    public List<EmployeeDto> getAllEmployees() {
        return repo.findAll().stream().map(mapper::toDto).toList();
    }

    @Override
    public EmployeeDto updateEmployee(EmployeeDto dto, Long id) {
        Employee employee = repo.findById(id).orElseThrow(() -> new ResourceNotFoundException("Employee Not Found"));

        employee.setFirstName(dto.getFirstName());
        employee.setLastName(dto.getLastName());
        employee.setEmail(dto.getEmail());

        Employee updated = repo.save(employee);

        return mapper.toDto(updated);
    }

    @Override
    public void deleteEmployee(Long id) {
        Employee employee = repo.findById(id).orElseThrow(() -> new ResourceNotFoundException("Employee Not Found"));
        repo.delete(employee);
    }
}
