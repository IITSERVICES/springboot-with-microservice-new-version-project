package com.iits.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.iits.entity.Employee;
import com.iits.services.EmployeeService;

@RestController
@RequestMapping("/api/v1/")
public class EmployeeController {

    private final EmployeeService employeeService;

    public EmployeeController(EmployeeService employeeService) {

        this.employeeService = employeeService;
    }

    // =====================================================
    // 1. ADD EMPLOYEE
    // =====================================================

    @PostMapping("employees")
    public ResponseEntity<Employee> addEmployee(
            @RequestBody Employee employee) {

        Employee addEmployee =
                this.employeeService.addEmployee(employee);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(addEmployee);
    }

    // =====================================================
    // 2. UPDATE EMPLOYEE
    // =====================================================

    @PutMapping("employees/{id}")
    public ResponseEntity<?> updateEmployeeById(
            @PathVariable int id,
            @RequestBody Employee employee) {

        Employee e =
                this.employeeService
                    .updateEmployeeById(id, employee);

        return (e == null)
                ? ResponseEntity
                    .status(HttpStatus.NOT_FOUND)
                    .body("EMPLOYEE NOT FOUND")

                : ResponseEntity
                    .status(HttpStatus.OK)
                    .body(e);
    }

    // =====================================================
    // 3. DELETE EMPLOYEE
    // =====================================================

    @DeleteMapping("employees/{id}")
    public ResponseEntity<Employee> deleteEmployeeById(
            @PathVariable int id) {

        Employee e =
                this.employeeService
                    .deleteEmployeeById(id);

        return ResponseEntity.ok(e);
    }

    // =====================================================
    // 4. GET EMPLOYEE BY ID
    // =====================================================

    @GetMapping("employees/{id}")
    public ResponseEntity<Employee> getEmployeeById(
            @PathVariable int id) {

        Employee e =
                this.employeeService
                    .getEmployeeById(id);

        return ResponseEntity.ok(e);
    }

    // =====================================================
    // 5. GET EMPLOYEE + DEPARTMENT
    // =====================================================

    @GetMapping("employees/dept/{id}")
    public ResponseEntity<Response> getAllEmployeeAndDepart(
            @PathVariable("id") int id) {

        // Employee information
        Employee employee =
                this.employeeService.getEmployeeById(id);

        // Department information
        // Circuit Breaker is inside EmployeeService
        Department department =
                this.employeeService.getDepartment(id);

        // Create combined response
        Response response = new Response();

        response.setEmployee(employee);
        response.setDepartment(department);

        return ResponseEntity
                .status(HttpStatus.OK)
                .body(response);
    }
}