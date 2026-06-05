package com.company.hrms.dto;

import com.company.hrms.entity.LeaveStatus;
import com.company.hrms.entity.LeaveType;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Getter
@Setter
@Builder
public class LeaveResponse {

    private Long leaveId;

    private Long employeeId;

    private String employeeName;

    private LeaveType leaveType;

    private LocalDate startDate;

    private LocalDate endDate;

    private String reason;

    private LeaveStatus status;

    private String approvedBy;

    private LocalDateTime appliedDate;

    private LocalDateTime decisionDate;
}