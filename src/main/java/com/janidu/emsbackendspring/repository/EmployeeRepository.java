package com.janidu.emsbackendspring.repository;

import com.janidu.emsbackendspring.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmployeeRepository extends JpaRepository<Employee, Long> {
}
