package com.leave.management.dto;

import java.time.LocalDate;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class LeaveRequestDto {

    private String empId;
    private String employeeName;
    private String email;
    private String leaveType;
    private LocalDate fromDate;
    private LocalDate toDate;
    private String reason;
}