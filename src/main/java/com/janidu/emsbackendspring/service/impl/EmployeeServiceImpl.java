package com.janidu.emsbackendspring.service.impl;

import com.janidu.emsbackendspring.dto.EmployeeDto;
import com.janidu.emsbackendspring.entity.Employee;
import com.janidu.emsbackendspring.exception.ResourceNotFoundException;
import com.janidu.emsbackendspring.mapper.EmployeeMapper;
import com.janidu.emsbackendspring.repository.EmployeeRepository;
import com.janidu.emsbackendspring.service.EmployeeService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@AllArgsConstructor
public class EmployeeServiceImpl implements EmployeeService {


    private EmployeeRepository employeeRepository;

    @Override
    public EmployeeDto createEmployee(EmployeeDto employeeDto) {
        Employee employee = EmployeeMapper.mapToEmployee(employeeDto);
        Employee savedEmloyee = employeeRepository.save(employee);
        return EmployeeMapper.mapToEmployeeDto(savedEmloyee);
    }


    @Override
    public EmployeeDto getEmpoyeeById(Long employeeId) {
        Employee employee =  isEmployeeExists(employeeId);
        return EmployeeMapper.mapToEmployeeDto(employee);
    }

    @Override
    public List<EmployeeDto> getAllEmployees() {
        List<Employee> employees = employeeRepository.findAll();
        return employees.stream().map((employee) -> EmployeeMapper.mapToEmployeeDto(employee))
                .collect(Collectors.toList());
    }

    @Override
    public EmployeeDto updateEmployee(Long employeeId, EmployeeDto updatedEmployee) {
        Employee employee =  isEmployeeExists(employeeId);
        employee.setFirstName(updatedEmployee.getFirstName());
        employee.setLastName(updatedEmployee.getLastName());
        employee.setEmail(updatedEmployee.getEmail());

        Employee updatedemployee = employeeRepository.save(employee);
        return EmployeeMapper.mapToEmployeeDto(updatedemployee);
    }

    @Override
    public void deleteEmployee(Long employeeId) {
    Employee employee =  isEmployeeExists(employeeId);
        employeeRepository.deleteById(employeeId);
    }

    public Employee isEmployeeExists(Long employeeId) {
       return employeeRepository.findById(employeeId)
                .orElseThrow(() -> new ResourceNotFoundException("Employee with id: " + employeeId + " not found"));
    }

}
