package com.example.smart_harms.repository;

import com.example.smart_harms.entity.LeaveEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface LeaveRepository extends JpaRepository<LeaveEntity,Integer> {
    List<LeaveEntity>findByEmployeeId(int employeeId);
}
