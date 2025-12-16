package com.codegnan.dao;

import java.util.List;

import com.codegnan.exceptions.EmployeeNotFoundException;

import co.codegnan.model.Employee;

public interface EmployeeDao {
	public void save(Employee employee);
	public List<Employee>findAll();
	public Employee findBy(int id) throws EmployeeNotFoundException;
	public void update(Employee employee) throws EmployeeNotFoundException;
	public void deleteById(int id) throws EmployeeNotFoundException;
	

}
