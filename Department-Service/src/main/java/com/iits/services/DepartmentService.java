package com.iits.services;

import org.springframework.stereotype.Service;

import com.iits.entity.Department;
import com.iits.repository.DepartmentRepository;

@Service
public class DepartmentService {

	private DepartmentRepository departmentRepository;

	public DepartmentService(DepartmentRepository departmentRepository) {
		this.departmentRepository = departmentRepository;
	}

	public String addDepartment(Department department) {
		this.departmentRepository.save(department);
		return "SUCCESSFULLY STORED";
	}

	public Department getDepartmentByID(int id) {
		return this.departmentRepository.findById(id).get();
	}

}
