package com.employeeapp.model;

import java.time.LocalDate;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.MapKeyJoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.SequenceGenerator;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data
@Entity
public class Employee {

	@Column(length = 20)
	private String empName;
	@Id
	@SequenceGenerator(name = "emp_gen", sequenceName = "employee_seq", initialValue = 1000, allocationSize = 1)
	@GeneratedValue(generator = "emp_gen", strategy = GenerationType.AUTO)
	private Integer empId;
	
	@Column(length = 20)
	private String department;
	
	private double salary;
	
	@OneToOne(cascade = CascadeType.PERSIST)
	@JoinColumn(name = "address_id")
	private Address address;
	
	@Column(name = "joining_date")
	private LocalDate joiningDate;
}
