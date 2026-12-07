package com.example.smart_harms.repository;

import com.example.smart_harms.entity.EmployeeEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmployeeRepository extends JpaRepository<EmployeeEntity,Integer> {
    boolean existsByEmail(String email);

}
