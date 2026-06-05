package com.company.hrms.service;

import com.company.hrms.entity.Employee;
import com.company.hrms.entity.EmployeeStatus;
import com.company.hrms.entity.Role;
import com.company.hrms.entity.User;
import com.company.hrms.exception.EmployeeNotFoundException;
import com.company.hrms.repository.AttendanceRepository;
import com.company.hrms.repository.EmployeeRepository;
import com.company.hrms.repository.LeaveRepository;
import com.company.hrms.repository.UserRepository;

import lombok.RequiredArgsConstructor;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class EmployeeService {

        private final EmployeeRepository employeeRepository;

        private final UserRepository userRepository;

        private final AttendanceRepository attendanceRepository;

        private final LeaveRepository leaveRepository;

        private final PasswordEncoder passwordEncoder;

        private final AuditLogService auditLogService;

        public Employee saveEmployee(Employee employee) {

                if (employee.getJoiningDate() == null) {
                        employee.setJoiningDate(LocalDate.now());
                }

                if (employee.getStatus() == null) {
                        employee.setStatus(EmployeeStatus.ACTIVE);
                }

                User user = User.builder()
                                .username(employee.getEmail())
                                .password(passwordEncoder.encode("Temp@123"))
                                .role(Role.EMPLOYEE)
                                .build();

                user = userRepository.save(user);

                employee.setUser(user);

                Employee savedEmployee = employeeRepository.save(employee);

                auditLogService.log(
                                "EMPLOYEE_CREATED",
                                "ADMIN",
                                "Employee Created : "
                                                + savedEmployee.getEmployeeCode());

                return savedEmployee;
        }

        public Employee getEmployee(Long id) {

                return employeeRepository.findById(id)
                                .orElseThrow(() -> new EmployeeNotFoundException(
                                                "Employee not found with id : " + id));
        }

        public List<Employee> getAllEmployees() {

                return employeeRepository.findAll();
        }

        public Employee updateEmployee(
                        Long id,
                        Employee updatedEmployee) {

                Employee employee = getEmployee(id);

                employee.setFirstName(
                                updatedEmployee.getFirstName());

                employee.setLastName(
                                updatedEmployee.getLastName());

                employee.setPhone(
                                updatedEmployee.getPhone());

                employee.setDepartment(
                                updatedEmployee.getDepartment());

                employee.setDesignation(
                                updatedEmployee.getDesignation());

                employee.setSalary(
                                updatedEmployee.getSalary());

                employee.setStatus(
                                updatedEmployee.getStatus());

                employee.setProfileImage(
                                updatedEmployee.getProfileImage());

                Employee savedEmployee = employeeRepository.save(employee);

                auditLogService.log(
                                "EMPLOYEE_UPDATED",
                                "ADMIN",
                                "Employee Updated : "
                                                + savedEmployee.getEmployeeCode());

                return savedEmployee;
        }

        @Transactional
        public void deleteEmployee(Long id) {

                Employee employee = getEmployee(id);

                auditLogService.log(
                                "EMPLOYEE_DELETED",
                                "ADMIN",
                                "Employee Deleted : "
                                                + employee.getEmployeeCode());

                attendanceRepository.deleteAll(
                                attendanceRepository.findByEmployee(employee));

                leaveRepository.deleteAll(
                                leaveRepository.findByEmployee(employee));

                if (employee.getUser() != null) {
                        userRepository.delete(employee.getUser());
                }

                employeeRepository.delete(employee);
        }
}