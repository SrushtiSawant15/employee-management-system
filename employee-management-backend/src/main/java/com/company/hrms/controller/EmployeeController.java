package com.company.hrms.controller;

import com.company.hrms.entity.Employee;
import com.company.hrms.service.EmployeeService;

import lombok.RequiredArgsConstructor;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/employees")
@RequiredArgsConstructor
public class EmployeeController {

        private final EmployeeService employeeService;

        @PostMapping
        public ResponseEntity<Employee> addEmployee(
                        @RequestBody Employee employee) {

                return ResponseEntity.ok(
                                employeeService.saveEmployee(employee));
        }

        @PutMapping("/{id}")
        public ResponseEntity<Employee> updateEmployee(
                        @PathVariable Long id,
                        @RequestBody Employee employee) {

                return ResponseEntity.ok(
                                employeeService.updateEmployee(
                                                id,
                                                employee));
        }

        @GetMapping("/{id}")
        public ResponseEntity<Employee> getEmployee(
                        @PathVariable Long id) {

                return ResponseEntity.ok(
                                employeeService.getEmployee(id));
        }

        @GetMapping
        public ResponseEntity<List<Employee>> getAllEmployees() {

                return ResponseEntity.ok(
                                employeeService.getAllEmployees());
        }

        @DeleteMapping("/{id}")
        public ResponseEntity<String> deleteEmployee(
                        @PathVariable Long id) {

                employeeService.deleteEmployee(id);

                return ResponseEntity.ok(
                                "Employee deleted successfully");
        }
}