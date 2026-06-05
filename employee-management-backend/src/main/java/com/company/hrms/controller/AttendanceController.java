package com.company.hrms.controller;

import com.company.hrms.entity.Attendance;
import com.company.hrms.service.AttendanceService;

import lombok.RequiredArgsConstructor;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/attendance")
@RequiredArgsConstructor
public class AttendanceController {

    private final AttendanceService attendanceService;

    @PostMapping("/checkin/{employeeId}")
    public ResponseEntity<Attendance> checkIn(
            @PathVariable Long employeeId) {

        return ResponseEntity.ok(
                attendanceService.checkIn(employeeId));
    }

    @PutMapping("/checkout/{attendanceId}")
    public ResponseEntity<Attendance> checkOut(
            @PathVariable Long attendanceId) {

        return ResponseEntity.ok(
                attendanceService.checkOut(attendanceId));
    }

    @GetMapping("/{employeeId}")
    public ResponseEntity<List<Attendance>> getAttendance(
            @PathVariable Long employeeId) {

        return ResponseEntity.ok(
                attendanceService.getAttendance(employeeId));
    }
}