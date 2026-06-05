package com.company.hrms.repository;

import com.company.hrms.entity.Employee;
import com.company.hrms.entity.LeaveRequest;
import com.company.hrms.entity.LeaveStatus;

import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;

public interface LeaveRepository
        extends JpaRepository<LeaveRequest, Long> {

    List<LeaveRequest> findByEmployee(
            Employee employee);

    List<LeaveRequest> findByStatus(
            LeaveStatus status);

    List<LeaveRequest> findByEmployeeAndStatus(
            Employee employee,
            LeaveStatus status);
}