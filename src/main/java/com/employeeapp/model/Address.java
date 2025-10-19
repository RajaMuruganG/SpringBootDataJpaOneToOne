package com.employeeapp.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.SequenceGenerators;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data
@Entity
public class Address {

	@Id
	@SequenceGenerator(name = "add_gen", sequenceName = "address_seq", initialValue = 100, allocationSize = 10)
	@GeneratedValue(strategy = GenerationType.AUTO, generator ="add_gen")
	private Integer addressId;
	private String city;
	private String state;
}
