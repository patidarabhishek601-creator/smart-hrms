package com.example.smart_harms.controller;

import com.example.smart_harms.entity.AttendanceEntity;
import com.example.smart_harms.service.AttendanceService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/attendance")
@RequiredArgsConstructor
public class AttendanceController {
    private final AttendanceService service;
    @PostMapping("/punch-in/{empId}")
    public AttendanceEntity punchIn(@PathVariable int empId){
        return service.punchIn(empId);
    }
    @PostMapping("/punch-out/{empId}")
    public AttendanceEntity punchOut(@PathVariable int empId){
        return service.punchOut(empId);
    }
}
