package com.example.smart_harms.service;

import com.example.smart_harms.entity.AttendanceEntity;
import com.example.smart_harms.repository.AttendanceRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class AttendanceService {
    private final AttendanceRepository repository;
    public AttendanceEntity punchIn(int empId){
        LocalDate today=LocalDate.now();
        Optional<AttendanceEntity>existing=repository.findByEmployeeIdAndDate(empId,today);
        if(existing.isPresent()){
            throw new RuntimeException("Aaj ka punch-In phele se ho gaya hai");
        }
        AttendanceEntity att=new AttendanceEntity();
        att.setEmployeeId(empId);
        att.setDate(today);
        att.setPunchIn(LocalTime.now());
        att.setStatus("PRESENT");
        return repository.save(att);
    }
    public AttendanceEntity punchOut(int empId){
        LocalDate today=LocalDate.now();
        AttendanceEntity att=repository.findByEmployeeIdAndDate(empId,today)
                .orElseThrow(()->new RuntimeException("pehle Punch-In karo"));
        att.setPunchout(LocalTime.now());
        return repository.save(att);
    }

}
