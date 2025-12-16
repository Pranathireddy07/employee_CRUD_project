package com.codegnan.controller;
import java.util.List;

import com.codegnan.exceptions.EmployeeNotFoundException;
import com.codegnan.service.EmployeeService;
import com.codegnan.service.EmployeeServiceImpl;

import co.codegnan.model.Employee;


public class EmployeeApp {

	public static void main(String[] args) {
	EmployeeService service= new EmployeeServiceImpl();
	/*
	service.addEmployee(new Employee(104,"mallikharjuna","finance",50000));
	service.addEmployee(new Employee(105,"arjunsarkar","it",60000));
	service.addEmployee(new Employee(106,"nithya","development",37000));
	System.out.println("Id\tNAME\tDEPARTMENT\tSALARY");
	System.out.println("-----------------");
	List<Employee> all=service.getAllEmployees();
	for(Employee e:all) {
		
			System.out.println(e);
		}*/
	//fetching the records with id 104
/*	System.out.println("fetching the records with id 103");
	try {
		Employee fetchEmployee=service.getEmployeeById(103);
		System.out.println(fetchEmployee);
	} catch (EmployeeNotFoundException e1) {
		// TODO Auto-generated catch block
		e1.printStackTrace();
	}*/
	/*System.out.println("update employee id 104");
	try {
		service.updateEmployee(new Employee(104,"mounika","hr",25000));
	} catch (EmployeeNotFoundException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}*/
	try {
		service.deleteEmployee(104);
	} catch (EmployeeNotFoundException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
	
	}
	
	
	

	}


