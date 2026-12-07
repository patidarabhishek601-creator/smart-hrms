package com.example.smart_harms.service;

import com.example.smart_harms.entity.EmployeeEntity;
import com.example.smart_harms.entity.PayrollEntity;
import com.example.smart_harms.repository.EmployeeRepository;
import com.example.smart_harms.repository.PayrollRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class PayrollService {
    private final PayrollRepository payrollRepository;
    private final EmployeeRepository employeeRepository;
    public PayrollEntity generatePayroll(int empId,String month,double deduction){
        EmployeeEntity emp=employeeRepository.findById(empId)
                .orElseThrow(()->new RuntimeException("Employee nahi mila"));
        double basic=emp.getSalary();
        double net=basic-deduction;
        PayrollEntity pay=new PayrollEntity();
        pay.setEmployeeId(empId);
        pay.setMonth(month);
        pay.setBasicSalary(basic);
        pay.setDeduction(deduction);
        pay.setNetSalary(net);
        pay.setPayDate(LocalDate.now());
        pay.setStatus("PENDING");
        return payrollRepository.save(pay);
    }
    public List<PayrollEntity>getByEmployee(int empId){
        return payrollRepository.findByEmployeeId(empId);
    }
    public PayrollEntity markAsPaid(int id){
        PayrollEntity pay=payrollRepository.findById(id)
                .orElseThrow(()->new RuntimeException("Payroll nahi mili"));
        pay.setStatus("PAID");
        return payrollRepository.save(pay);
    }
}
