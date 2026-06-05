package com.company.hrms.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Builder
@AllArgsConstructor
public class DashboardStats {

    private long totalEmployees;

    private long activeEmployees;

    private long presentToday;

    private long absentToday;

    private long pendingLeaves;

    private long approvedLeaves;
}