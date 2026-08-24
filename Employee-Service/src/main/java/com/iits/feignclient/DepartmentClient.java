package com.iits.feignclient;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.iits.controller.Department;

@FeignClient(name = "DEPARTMENT-SERVICE", 
url = "http://localhost:8002")
public interface DepartmentClient {

	@GetMapping("/dept/{id}")
	Department getDepartment(@PathVariable("id") int id);
}