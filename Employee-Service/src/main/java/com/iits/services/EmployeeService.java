package com.iits.services;

import java.util.Optional;

import org.springframework.stereotype.Service;

import com.iits.controller.Department;
import com.iits.entity.Employee;
import com.iits.exceptions.EmployeeNotFoundException;
import com.iits.feignclient.DepartmentClient;
import com.iits.repository.EmployeeRepository;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;

@Service
public class EmployeeService {

    private EmployeeRepository employeeRepository;

    private DepartmentClient departmentClient;

    public EmployeeService(
            EmployeeRepository employeeRepository,
            DepartmentClient departmentClient) {

        this.employeeRepository = employeeRepository;
        this.departmentClient = departmentClient;
    }

    // ADD EMPLOYEE
    public Employee addEmployee(Employee employee) {

        return this.employeeRepository.save(employee);
    }

    // UPDATE EMPLOYEE
    public Employee updateEmployeeById(
            int id,
            Employee employee) {

        Optional<Employee> op =
                this.isExistOrNot(id, employee);

        if (op.isPresent()) {

            Employee e = op.get();

            e.setEname(employee.getEname());
            e.setEsalary(employee.getEsalary());

            return this.employeeRepository.save(e);
        }

        return null;
    }

    // CHECK EMPLOYEE EXISTS
    public Optional<Employee> isExistOrNot(
            int id,
            Employee employee) {

        return this.employeeRepository.findById(id);
    }

    // DELETE EMPLOYEE
    public Employee deleteEmployeeById(int id) {

        Employee e = this.employeeRepository
                .findById(id)
                .orElseThrow(() ->
                        new EmployeeNotFoundException(
                                "EMPLOYEE NOT FOUND"
                        )
                );

        this.employeeRepository.deleteById(id);

        return e;
    }

    // GET EMPLOYEE BY DEPARTMENT ID
    public Employee getEmployeeById(int id) {

        Employee e = this.employeeRepository
                .findByDeptId(id)
                .orElseThrow(() ->
                        new EmployeeNotFoundException(
                                "EMPLOYEE NOT FOUND"
                        )
                );

        return e;
    }

    // =====================================================
    // FEIGN + RESILIENCE4J
    // =====================================================

    @CircuitBreaker(
            name = "department-service",
            fallbackMethod = "departmentFallback"
    )
    public Department getDepartment(int id) {

        System.out.println("Calling Department Service...");

        return this.departmentClient.getDepartment(id);
    }

    // FALLBACK METHOD
    // Must have same parameters + Exception

    public Department departmentFallback(
            int id,
            Exception ex) {

        System.out.println(
                "Fallback Executed: " + ex.getMessage()
        );

        Department department = new Department();

        department.setDeptId(id);
        department.setDeptName(
                "Department Service Unavailable"
        );

        return department;
    }
}