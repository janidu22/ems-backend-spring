package com.janidu.emsbackendspring.service;

import com.janidu.emsbackendspring.dto.EmployeeDto;
import com.janidu.emsbackendspring.entity.Employee;

import java.util.List;


public interface EmployeeService {
    EmployeeDto createEmployee(EmployeeDto employeeDto);
    EmployeeDto getEmpoyeeById(Long emloyeeId);
    List<EmployeeDto> getAllEmployees();
    EmployeeDto updateEmployee(Long employeeId,EmployeeDto updatedEmployee);
    void deleteEmployee(Long employeeId);
}
