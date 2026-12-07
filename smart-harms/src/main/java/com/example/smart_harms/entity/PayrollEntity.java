package com.example.smart_harms.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
@Entity
@Table(name = "payroll")
public class PayrollEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private int employeeId;
    private String month;
    private Double basicSalary;
    private Double deduction;
    private Double netSalary;
    private LocalDate payDate;
    private String status="PENDING";
}
