package com.codegnan.service;
import java.util.List;

import com.codegnan.dao.EmployeeDao;
import com.codegnan.dao.EmployeeDaoImpl;
import com.codegnan.exceptions.EmployeeNotFoundException;

import co.codegnan.model.Employee;

public class EmployeeServiceImpl implements EmployeeService{
EmployeeDao dao=new EmployeeDaoImpl();

	
	public void addEmployee(Employee employee) {
		dao.save(employee);
		
	}

	public List<Employee> getAllEmployees() {
		// TODO Auto-generated method stub
		return dao.findAll();
	}


	public Employee getEmployeeById(int id) throws EmployeeNotFoundException {
		// TODO Auto-generated method stub
		return dao.findBy(id);
	}


	public void updateEmployee(Employee employee) throws EmployeeNotFoundException {
		dao.update(employee);
		
	}

	
	public void deleteEmployee(int id) throws EmployeeNotFoundException {
		dao.deleteById(id);
		
	}


}
