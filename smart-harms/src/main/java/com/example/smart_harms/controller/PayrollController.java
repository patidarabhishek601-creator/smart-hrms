package com.example.smart_harms.controller;

import com.example.smart_harms.entity.PayrollEntity;
import com.example.smart_harms.service.PayrollService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/payroll")
@RequiredArgsConstructor
public class PayrollController {
    private final PayrollService service;
    @PostMapping("/generate/{empId}")
    public PayrollEntity generate(@PathVariable int empId,
                                  @RequestParam String month,
                                  @RequestParam double deduction){
        return service.generatePayroll(empId, month, deduction);
    }
    @GetMapping("/employee/{empId}")
    public List<PayrollEntity>getByEmployee(@PathVariable int empId){
        return service.getByEmployee(empId);
    }
    @PutMapping("/{id}/paid")
    public PayrollEntity markAsPaid(@PathVariable int id){
        return service.markAsPaid(id);
    }


}
