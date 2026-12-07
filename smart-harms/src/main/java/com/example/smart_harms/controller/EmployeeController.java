package com.example.smart_harms.controller;

import com.example.smart_harms.entity.EmployeeEntity;
import com.example.smart_harms.service.EmployeeService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequiredArgsConstructor
@RestController
@RequestMapping("/api/employee")
@CrossOrigin(origins = "*")
public class EmployeeController {
    private final EmployeeService service;
    @PostMapping("/add")
    public EmployeeEntity add(@Valid @RequestBody EmployeeEntity emp){
        return service.addEmployee(emp);
    }
    @GetMapping("/all")
    public List<EmployeeEntity>getAll(){
        return service.getAll();
    }
    @GetMapping("/{id}")
    public EmployeeEntity getById(@PathVariable int id){
        return service.getById(id);
    }
    @DeleteMapping("/{id}")
    public String delete(@PathVariable int id){
        service.deleteById(id);
        return "Employee Delete ho gaya ID"+id;
    }
}
