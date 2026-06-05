package com.company.hrms.service;

import com.company.hrms.entity.Attendance;
import com.company.hrms.entity.AttendanceStatus;
import com.company.hrms.entity.Employee;
import com.company.hrms.entity.LeaveRequest;
import com.company.hrms.entity.LeaveStatus;
import com.company.hrms.repository.AttendanceRepository;
import com.company.hrms.repository.EmployeeRepository;
import com.company.hrms.repository.LeaveRepository;

import lombok.RequiredArgsConstructor;

import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class AttendanceService {

    private final AttendanceRepository attendanceRepository;

    private final EmployeeRepository employeeRepository;

    private final LeaveRepository leaveRepository;

    private final AuditLogService auditLogService;

    public Attendance checkIn(Long employeeId) {

        Employee employee = employeeRepository.findById(employeeId)
                .orElseThrow(() -> new RuntimeException("Employee not found"));

        attendanceRepository
                .findByEmployeeAndAttendanceDate(
                        employee,
                        LocalDate.now())
                .ifPresent(attendance -> {
                    throw new RuntimeException(
                            "Already checked in today");
                });

        List<LeaveRequest> approvedLeaves = leaveRepository.findByEmployeeAndStatus(
                employee,
                LeaveStatus.APPROVED);

        LocalDate today = LocalDate.now();

        boolean onLeave = approvedLeaves.stream()
                .anyMatch(leave -> !today.isBefore(leave.getStartDate())
                        &&
                        !today.isAfter(leave.getEndDate()));

        if (onLeave) {
            throw new RuntimeException(
                    "Cannot mark attendance while on leave");
        }

        Attendance attendance = Attendance.builder()
                .employee(employee)
                .attendanceDate(today)
                .checkIn(LocalDateTime.now())
                .status(AttendanceStatus.PRESENT)
                .build();

        Attendance savedAttendance = attendanceRepository.save(attendance);

        auditLogService.log(
                "ATTENDANCE_CHECKIN",
                employee.getEmail(),
                "Check-in successful");

        return savedAttendance;
    }

    public Attendance checkOut(Long attendanceId) {

        Attendance attendance = attendanceRepository.findById(attendanceId)
                .orElseThrow(() -> new RuntimeException("Attendance not found"));

        if (attendance.getCheckIn() == null) {
            throw new RuntimeException(
                    "Check-in not found");
        }

        if (attendance.getCheckOut() != null) {
            throw new RuntimeException(
                    "Already checked out");
        }

        attendance.setCheckOut(
                LocalDateTime.now());

        Attendance savedAttendance = attendanceRepository.save(attendance);

        auditLogService.log(
                "ATTENDANCE_CHECKOUT",
                attendance.getEmployee().getEmail(),
                "Check-out successful");

        return savedAttendance;
    }

    public List<Attendance> getAttendance(Long employeeId) {

        Employee employee = employeeRepository.findById(employeeId)
                .orElseThrow(() -> new RuntimeException("Employee not found"));

        return attendanceRepository.findByEmployee(employee);
    }
}