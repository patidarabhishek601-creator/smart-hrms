package com.example.smart_harms.controller;

import com.example.smart_harms.entity.LeaveEntity;
import com.example.smart_harms.service.LeaveService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/leave")
@RequiredArgsConstructor
public class LeaveController {
    private final LeaveService service;
    @PostMapping("/apply")
    public LeaveEntity apply(@RequestBody LeaveEntity leave){
        return service.applyLeave(leave);
    }
    @GetMapping("/employee/{empId}")
    public List<LeaveEntity>getByEmployee(@PathVariable int empId){
        return service.getLeavesByEmployee(empId);
    }
    @PutMapping("/{id}/status?status=APPROVED")
    public LeaveEntity updateStatus(@PathVariable int id,@RequestParam String status){
        return service.updateStatus(id, status);
    }
}
