package com.employeeapp;

import java.util.Arrays;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import com.employeeapp.service.IEmployeeService;

@SpringBootApplication
public class SpringDatajpaOnetooneApplication implements CommandLineRunner {

	public static void main(String[] args) {
		SpringApplication.run(SpringDatajpaOnetooneApplication.class, args);
	}

	
	@Autowired
	IEmployeeService employeeService;
	
	@Override
	public void run(String... args) throws Exception {
		
//		employeeService.addEmployees(employeeService.getAllEmployeeRecord());
		System.out.println();
		System.out.println("-------------------------------");
		System.out.println("Get All Employee Sorted by Name");
		System.out.println("-------------------------------");
		employeeService.getAll("empName").forEach(System.out::println);
		System.out.println();
		
		
		System.out.println("-------------------------------");
		System.out.println("Get All Employee by Dept and City");
		System.out.println("-------------------------------");
		employeeService.getByDeptCity("IT","Chennai").forEach(System.out::println);
		System.out.println();
		
		System.out.println("-------------------------------");
		System.out.println("Get All Employee by City");
		System.out.println("-------------------------------");
		employeeService.getByCity("Chennai").forEach(System.out::println);
		System.out.println();
		
		
		System.out.println("-------------------------------");
		System.out.println("Get All Employee by Less Salary and City");
		System.out.println("-------------------------------");
		employeeService.getBySalaryCity(61000,"Chennai").forEach(System.out::println);
		System.out.println();
		
		
		System.out.println("-------------------------------");
		System.out.println("Get All Employee by Dept and City");
		System.out.println("-------------------------------");
		employeeService.getByDeptCity("IT",Arrays.asList("Chennai","Mumbai","Delhi")).forEach(System.out::println);
		System.out.println();
		
		
		System.out.println("-------------------------------");
		System.out.println("Get All Employee by JOININING YR");
		System.out.println("-------------------------------");
		employeeService.getByJoiningYear(2020).forEach(System.out::println);
		System.out.println();
	}

}
