package com.employeeapp.service;

import java.util.List;

import com.employeeapp.exception.EmployeeNotFoundException;
import com.employeeapp.model.EmployeeDto;

public interface IEmployeeService {

	//crud operation
		List<EmployeeDto> getAllEmployeeRecord();
		void addEmployees(List<EmployeeDto> employeeDtos);
		void addEmployee(EmployeeDto employeeDto);
		void updateEmployee(EmployeeDto employeeDto);
		void deleteEmployee(int employeeId); 
		List<EmployeeDto> getAll(String propertyChoice) throws EmployeeNotFoundException;
		EmployeeDto getById(int employeeId)throws EmployeeNotFoundException;
		
		List<EmployeeDto> getByJoiningYear(int year) throws EmployeeNotFoundException;
		List<EmployeeDto> getByDepartment(String dept) throws EmployeeNotFoundException;
		List<EmployeeDto> getByCity(String city) throws EmployeeNotFoundException;
		List<EmployeeDto> getByDeptCity(String dept,String city) throws EmployeeNotFoundException;
		List<EmployeeDto> getByDeptCity(String dept,List<String> citys) throws EmployeeNotFoundException;
		List<EmployeeDto> getBySalaryCity(double salary, String city) throws EmployeeNotFoundException;
}
