package com.company.hrms.service;

import com.company.hrms.entity.Employee;
import com.company.hrms.entity.LeaveRequest;
import com.company.hrms.entity.LeaveStatus;
import com.company.hrms.repository.EmployeeRepository;
import com.company.hrms.repository.LeaveRepository;

import lombok.RequiredArgsConstructor;

import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class LeaveService {

    private final LeaveRepository leaveRepository;

    private final EmployeeRepository employeeRepository;

    private final AuditLogService auditLogService;

    public LeaveRequest applyLeave(
            LeaveRequest leaveRequest,
            Long employeeId) {

        Employee employee = employeeRepository.findById(employeeId)
                .orElseThrow(() -> new RuntimeException("Employee not found"));

        if (leaveRequest.getEndDate()
                .isBefore(leaveRequest.getStartDate())) {

            throw new RuntimeException(
                    "End date cannot be before start date");
        }

        List<LeaveRequest> existingLeaves = leaveRepository.findByEmployee(employee);

        for (LeaveRequest leave : existingLeaves) {

            boolean overlaps = leaveRequest.getStartDate()
                    .compareTo(leave.getEndDate()) <= 0
                    &&
                    leaveRequest.getEndDate()
                            .compareTo(leave.getStartDate()) >= 0;

            if (overlaps &&
                    leave.getStatus() == LeaveStatus.APPROVED) {

                throw new RuntimeException(
                        "Leave overlaps with approved leave");
            }
        }

        leaveRequest.setEmployee(employee);
        leaveRequest.setStatus(LeaveStatus.PENDING);

        LeaveRequest savedLeave = leaveRepository.save(leaveRequest);

        auditLogService.log(
                "LEAVE_APPLIED",
                employee.getEmail(),
                "Leave applied from "
                        + leaveRequest.getStartDate()
                        + " to "
                        + leaveRequest.getEndDate());

        return savedLeave;
    }

    public LeaveRequest approveLeave(
            Long leaveId,
            String approvedBy) {

        LeaveRequest leave = leaveRepository.findById(leaveId)
                .orElseThrow(() -> new RuntimeException("Leave not found"));

        leave.setStatus(LeaveStatus.APPROVED);

        leave.setApprovedBy(approvedBy);

        leave.setDecisionDate(
                LocalDateTime.now());

        LeaveRequest approvedLeave = leaveRepository.save(leave);

        auditLogService.log(
                "LEAVE_APPROVED",
                approvedBy,
                "Leave Id : " + leaveId);

        return approvedLeave;
    }

    public LeaveRequest rejectLeave(
            Long leaveId,
            String approvedBy) {

        LeaveRequest leave = leaveRepository.findById(leaveId)
                .orElseThrow(() -> new RuntimeException("Leave not found"));

        leave.setStatus(LeaveStatus.REJECTED);

        leave.setApprovedBy(approvedBy);

        leave.setDecisionDate(
                LocalDateTime.now());

        LeaveRequest rejectedLeave = leaveRepository.save(leave);

        auditLogService.log(
                "LEAVE_REJECTED",
                approvedBy,
                "Leave Id : " + leaveId);

        return rejectedLeave;
    }

    public List<LeaveRequest> getAllLeaves() {

        return leaveRepository.findAll();
    }
}