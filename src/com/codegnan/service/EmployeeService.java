package com.codegnan.service;

import java.util.List;

import com.codegnan.exceptions.EmployeeNotFoundException;

import co.codegnan.model.Employee;

public interface EmployeeService {
public void addEmployee(Employee employee);
public List<Employee> getAllEmployees();
public Employee getEmployeeById(int id) throws EmployeeNotFoundException;
public void updateEmployee(Employee employee) throws EmployeeNotFoundException;
public void deleteEmployee(int id) throws EmployeeNotFoundException;

}
