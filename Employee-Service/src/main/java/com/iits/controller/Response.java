package com.iits.controller;

import com.iits.entity.Employee;

public class Response {
	private Employee employee;
	private Department Department;

	public Response() {
		super();
	}

	public Employee getEmployee() {
		return employee;
	}

	public void setEmployee(Employee employee) {
		this.employee = employee;
	}

	public Department getDepartment() {
		return Department;
	}

	public void setDepartment(Department department) {
		Department = department;
	}

}
