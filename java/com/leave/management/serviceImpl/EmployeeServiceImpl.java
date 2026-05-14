package com.leave.management.serviceImpl;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.leave.management.dto.EmployeeDto;
import com.leave.management.model.Employee;
import com.leave.management.repository.EmployeeRepository;
import com.leave.management.service.EmployeeService;

@Service
public class EmployeeServiceImpl implements EmployeeService {

    private EmployeeRepository employeeRepository;
    public EmployeeServiceImpl(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

    @Override
    public ResponseEntity<List<Employee>> getEmployees() {
        try {
            List<Employee> employees = employeeRepository.findAll();
            if(employees.isEmpty()){
                return ResponseEntity.status(HttpStatus.NO_CONTENT).body(employees);
            }
            return ResponseEntity.ok(employees);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(null);
        }
    }

    @Override
    public ResponseEntity<Employee> addEmployee(EmployeeDto dto) {
        try {
            Employee employee = employeeRepository.findAll().stream()
                .filter(emp -> emp.getEmpId().equals(dto.getEmpId()))
                .findFirst()
                .orElse(null);
            
            if(employee != null){
                return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(employee);
            }


            Employee newEmployee = new Employee();

            newEmployee.setEmpId(dto.getEmpId());
            newEmployee.setName(dto.getName());
            newEmployee.setDesignation(dto.getDesignation());
            newEmployee.setGrade(dto.getGrade());
            newEmployee.setBranch(dto.getBranch());
            newEmployee.setBuilding(dto.getBuilding());
            newEmployee.setCurrentAddress(dto.getCurrentAddress());


            return ResponseEntity.status(HttpStatus.CREATED).body(employeeRepository.save(newEmployee));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(null);
        }
    }
    
}
