package com.example.smart_harms.service;

import com.example.smart_harms.entity.LeaveEntity;
import com.example.smart_harms.repository.LeaveRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class LeaveService {
    private final LeaveRepository repository;
    public LeaveEntity applyLeave(LeaveEntity leave){
        leave.setStatus("PENDING");
        return repository.save(leave);
    }
    public List<LeaveEntity>getLeavesByEmployee(int empId){
        return repository.findByEmployeeId(empId);
    }
    public LeaveEntity updateStatus(int id,String status){
        LeaveEntity leave=repository.findById(id).orElseThrow(()->new RuntimeException("Leave nahi mili"));
        leave.setStatus(status);
        return repository.save(leave);
    }
}
