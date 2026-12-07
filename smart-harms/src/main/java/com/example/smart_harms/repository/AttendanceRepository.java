package com.example.smart_harms.repository;

import com.example.smart_harms.entity.AttendanceEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.Optional;

public interface AttendanceRepository extends JpaRepository<AttendanceEntity,Integer> {

    Optional<AttendanceEntity> findByEmployeeIdAndDate(int employeeId, LocalDate date);
}
