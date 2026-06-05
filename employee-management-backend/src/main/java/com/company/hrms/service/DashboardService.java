package com.company.hrms.service;

import com.company.hrms.dto.DashboardStats;

import com.company.hrms.entity.LeaveStatus;

import com.company.hrms.repository.EmployeeRepository;
import com.company.hrms.repository.LeaveRepository;

import lombok.RequiredArgsConstructor;

import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class DashboardService {

        private final EmployeeRepository employeeRepository;

        private final LeaveRepository leaveRepository;

        public DashboardStats getDashboardStats() {

                long totalEmployees = employeeRepository.count();

                long pendingLeaves = leaveRepository.findByStatus(
                                LeaveStatus.PENDING)
                                .size();

                long approvedLeaves = leaveRepository.findByStatus(
                                LeaveStatus.APPROVED)
                                .size();

                return DashboardStats.builder()
                                .totalEmployees(totalEmployees)
                                .activeEmployees(totalEmployees)
                                .presentToday(0)
                                .absentToday(0)
                                .pendingLeaves(pendingLeaves)
                                .approvedLeaves(approvedLeaves)
                                .build();
        }
}