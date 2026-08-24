package com.iits.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.iits.entity.Department;


public interface DepartmentRepository extends JpaRepository<Department,Integer>{

}
