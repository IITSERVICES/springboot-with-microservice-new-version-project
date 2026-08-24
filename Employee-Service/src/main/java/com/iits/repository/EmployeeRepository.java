package com.iits.repository;

import java.util.Optional;

import org.springframework.data.repository.CrudRepository;
import com.iits.entity.Employee;

public interface EmployeeRepository extends CrudRepository<Employee,Integer>{

	Optional<Employee> findByDeptId(int id);

}
