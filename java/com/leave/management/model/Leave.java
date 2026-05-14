package com.leave.management.model;

import java.time.LocalDate;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;

@Entity
@Data
public class Leave {
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private long id;
    private String empId;
    private String employeeName;
    private String email;
    private String leaveType;
    private LocalDate fromDate;
    private LocalDate toDate;
    private String reason;
}
