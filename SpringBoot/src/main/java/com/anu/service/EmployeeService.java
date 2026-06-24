package com.anu.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.anu.entity.Employee;
import com.anu.repository.EmployeeRepository;
@Service
public class EmployeeService implements EmployeeServiceInterface
{
    @Autowired
    private EmployeeRepository emprepo;
	 @Override
	 public String registerDetails(Employee emp) {
		
		 int val=emprepo.save(emp).getId();
		 
		return "string"+val ;
	 }
     
     
}
