package com.anu.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.anu.entity.Employee;

public interface EmployeeRepository extends JpaRepository<Employee, Integer> {

}
