package com.example.smart_harms.repository;

import com.example.smart_harms.entity.PayrollEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PayrollRepository extends JpaRepository<PayrollEntity,Integer> {
    List<PayrollEntity> findByEmployeeId(int employeeId);
}
