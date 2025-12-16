package com.codegnan.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;
import java.util.ArrayList;

import com.codegnan.exceptions.EmployeeNotFoundException;
import com.codegnan.helper.ConnectionHelper;

import co.codegnan.model.Employee;

public class EmployeeDaoImpl implements EmployeeDao {

	@Override
	public void save(Employee employee) {
		String sql="insert into employee(id,name,salary,department)"
				+"values(?,?,?,?)";
		try(Connection con=ConnectionHelper.getConnection();
				PreparedStatement pst=con.prepareStatement(sql)){
			 pst.setInt(1, employee.getId());
			 pst.setString(2,employee.getName());
			 pst.setDouble(3,employee.getSalary());
			 pst.setString(4, employee.getDepartment());
			 int rowsAffected=pst.executeUpdate();
			 if(rowsAffected==1) {
				 System.out.println("employees saved"+employee);
			 }else {
				 System.out.println("employee not saved");
			 }
		}catch(SQLException e) {
			e.printStackTrace();
		}
		
	}

	@Override
	public List<Employee> findAll() {
		List<Employee>list=new ArrayList<>();
		String sql="select*from employee";
		try(Connection con=ConnectionHelper.getConnection();
				PreparedStatement pst=con.prepareStatement(sql)){
			ResultSet rs=pst.executeQuery();
			while(rs.next()) {
				list.add(new Employee(rs.getInt(1),rs.getString(2),rs.getString(3),rs.getDouble(4)));
				
			}
		}catch(SQLException e) {
			e.printStackTrace();
		}
		return list;
		
	}
	

	@Override
	public Employee findBy(int id) throws EmployeeNotFoundException {
	String sql="select * from employee where id=?";
	try(Connection con=ConnectionHelper.getConnection();
			PreparedStatement pst=con.prepareStatement(sql)){
		  pst.setInt(1, id);
		  ResultSet rs=pst.executeQuery();
		  if(rs.next()) {
			  return new Employee(rs.getInt(1),rs.getString(2),rs.getString(3),rs.getDouble(4));
	} else{
		throw new EmployeeNotFoundException("id not found: "+id);
	}
	}
				catch(SQLException e) {
					throw new EmployeeNotFoundException("database error: "+e.getMessage());
	}
	}

	@Override
	public void update(Employee employee) throws EmployeeNotFoundException {
		String sql="update employee set name=?,department=?,salary=? where id=?";
		try(Connection con=ConnectionHelper.getConnection();
				PreparedStatement pst=con.prepareStatement(sql)){
			pst.setString(1, employee.getName());
			pst.setString(2,employee.getDepartment());
			pst.setDouble(3, employee.getSalary());
			pst.setInt(4, employee.getId());
			int rowsAffected=pst.executeUpdate();
			if(rowsAffected==0) {
				throw new EmployeeNotFoundException
				("id not found for Update"+employee.getId());
			}
			System.out.println("updated : "+employee);
			
			
		}catch(SQLException e) {
			e.printStackTrace();
		}

				
		
	}

	@Override
	public void deleteById(int id) throws EmployeeNotFoundException {
		String sql="delete from employee where id=?";
		try(Connection con=ConnectionHelper.getConnection();
				PreparedStatement pst=con.prepareStatement(sql)){
			pst.setInt(1, id);
			int rowsAffected=pst.executeUpdate();
			if(rowsAffected==0) {
				throw new EmployeeNotFoundException
				("id not found for delete: "+id);
			}
			System.out.println("deleted id: "+id);
			
			
		}catch(SQLException e) {
			e.printStackTrace();
		}
		
	}
	

}
