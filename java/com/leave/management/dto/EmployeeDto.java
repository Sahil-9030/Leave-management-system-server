package com.leave.management.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class EmployeeDto {
    private String empId;
    private String name;
    private String designation;
    private String grade;
    private String branch;
    private String building;
    private String currentAddress;
}
