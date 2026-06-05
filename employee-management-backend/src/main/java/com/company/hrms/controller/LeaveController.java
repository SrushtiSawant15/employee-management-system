package com.company.hrms.controller;

import com.company.hrms.dto.LeaveApprovalRequest;
import com.company.hrms.entity.LeaveRequest;
import com.company.hrms.service.LeaveService;

import lombok.RequiredArgsConstructor;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/leaves")
@RequiredArgsConstructor
public class LeaveController {

    private final LeaveService leaveService;

    @PostMapping("/{employeeId}")
    public ResponseEntity<LeaveRequest> applyLeave(
            @RequestBody LeaveRequest leaveRequest,
            @PathVariable Long employeeId) {

        return ResponseEntity.ok(
                leaveService.applyLeave(
                        leaveRequest,
                        employeeId));
    }

    @PutMapping("/approve/{leaveId}")
    public ResponseEntity<LeaveRequest> approveLeave(
            @PathVariable Long leaveId,
            @RequestBody LeaveApprovalRequest request) {

        return ResponseEntity.ok(
                leaveService.approveLeave(
                        leaveId,
                        request.getApprovedBy()));
    }

    @PutMapping("/reject/{leaveId}")
    public ResponseEntity<LeaveRequest> rejectLeave(
            @PathVariable Long leaveId,
            @RequestBody LeaveApprovalRequest request) {

        return ResponseEntity.ok(
                leaveService.rejectLeave(
                        leaveId,
                        request.getApprovedBy()));
    }

    @GetMapping
    public ResponseEntity<List<LeaveRequest>> getAllLeaves() {

        return ResponseEntity.ok(
                leaveService.getAllLeaves());
    }
}