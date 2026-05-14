package com.leave.management.service;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;

import com.leave.management.dto.EmployeeDto;
import com.leave.management.model.Employee;

@Component
public interface  EmployeeService {
    public ResponseEntity<List<Employee>> getEmployees();
    public ResponseEntity<Employee> addEmployee(EmployeeDto dto);
}
