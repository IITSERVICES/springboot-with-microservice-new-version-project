package com.iits.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.iits.entity.Department;
import com.iits.services.DepartmentService;

@RestController
@RequestMapping("/dept/")
public class DepratmentController {


	private DepartmentService departmentService;

	public DepratmentController(DepartmentService departmentService) {
		this.departmentService=departmentService;
	}
	
	@GetMapping("{id}")
	public Department getDepartmentById(@PathVariable("id") int id) {
		return departmentService.getDepartmentByID(id);

	}

	@PostMapping("departments")
	public ResponseEntity<?> addDepartment(@RequestBody Department department) {
		String flag = this.departmentService.addDepartment(department);

		return ResponseEntity.status(HttpStatus.CREATED).body(flag);
	}

}
