package com.janidu.emsbackendspring.mapper;

import com.janidu.emsbackendspring.dto.EmployeeDto;
import com.janidu.emsbackendspring.entity.Employee;

public class EmployeeMapper {

    // employee to employeeDto
    public static EmployeeDto mapToEmployeeDto(Employee employee) {
        return new EmployeeDto(
                employee.getId(),
                employee.getFirstName(),
                employee.getLastName(),
                employee.getEmail());

    }
    //  employeeDto to employee
    public static Employee mapToEmployee(EmployeeDto employeeDto) {
        return new Employee(
                employeeDto.getId(),
                employeeDto.getFirstName(),
                employeeDto.getLastName(),
                employeeDto.getEmail()
        );
    }
}
