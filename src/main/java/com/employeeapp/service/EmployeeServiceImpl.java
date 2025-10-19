package com.employeeapp.service;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import com.employeeapp.exception.EmployeeNotFoundException;
import com.employeeapp.model.AddressDto;
import com.employeeapp.model.Employee;
import com.employeeapp.model.EmployeeDto;
import com.employeeapp.repo.EmployeeRepo;

@Service
public class EmployeeServiceImpl implements IEmployeeService {

	@Autowired
	EmployeeRepo empRepo;

	@Autowired
	ModelMapper mapper;

	@Override
	public void addEmployees(List<EmployeeDto> employeeDtos) {
		empRepo.saveAll(employeeDtos.stream().map(employeeDto -> mapper.map(employeeDto, Employee.class)).toList());
	}

	@Override
	public void addEmployee(EmployeeDto employeeDto) {
		empRepo.save(mapper.map(employeeDto, Employee.class));
	}

	@Override
	public void updateEmployee(EmployeeDto employeeDto) {
		empRepo.save(mapper.map(employeeDto, Employee.class));
	}

	@Override
	public void deleteEmployee(int employeeId) {
		empRepo.deleteById(employeeId);
	}

	@Override
	public List<EmployeeDto> getAll(String propertyChoice) throws EmployeeNotFoundException {

		List<EmployeeDto> employeeDtos = empRepo.findAll(Sort.by(propertyChoice)).stream().map(employee -> {
			EmployeeDto employeeDto = mapper.map(employee, EmployeeDto.class);
			employeeDto.setAddressDto(mapper.map(employee.getAddress(), AddressDto.class));
			return employeeDto;
		}).toList();

		if (employeeDtos.isEmpty())
			throw new EmployeeNotFoundException("Employee Not found");

		return employeeDtos;
	}

	@Override
	public EmployeeDto getById(int employeeId) throws EmployeeNotFoundException {

		Employee employee = empRepo.findById(employeeId)
				.orElseThrow(() -> new EmployeeNotFoundException("Employee Not Found"));
		return mapper.map(employee, EmployeeDto.class);
	}

	@Override
	public List<EmployeeDto> getByDepartment(String dept) {
		List<EmployeeDto> employeeDtos = empRepo.findByDepartment(dept).stream().map(employee -> {
			EmployeeDto employeeDto = mapper.map(employee, EmployeeDto.class);
			employeeDto.setAddressDto(mapper.map(employee.getAddress(), AddressDto.class));
			return employeeDto;
		}).toList();

		if (employeeDtos.isEmpty())
			throw new EmployeeNotFoundException("Employee Not found");

		return employeeDtos;
	}

	@Override
	public List<EmployeeDto> getByCity(String city) {
		List<EmployeeDto> employeeDtos = empRepo.findByAddressCity(city).stream().map(employee -> {
			EmployeeDto employeeDto = mapper.map(employee, EmployeeDto.class);
			employeeDto.setAddressDto(mapper.map(employee.getAddress(), AddressDto.class));
			return employeeDto;
		}).toList();

		if (employeeDtos.isEmpty())
			throw new EmployeeNotFoundException("Employee Not found");

		return employeeDtos;
	}

	@Override
	public List<EmployeeDto> getByDeptCity(String dept, String city) {
		List<EmployeeDto> employeeDtos = empRepo.findByDeptCity(dept, city).stream().map(employee -> {
			EmployeeDto employeeDto = mapper.map(employee, EmployeeDto.class);
			employeeDto.setAddressDto(mapper.map(employee.getAddress(), AddressDto.class));
			return employeeDto;
		}).toList();

		if (employeeDtos.isEmpty())
			throw new EmployeeNotFoundException("Employee Not found");

		return employeeDtos;
	}

	@Override
	public List<EmployeeDto> getBySalaryCity(double salary, String city) {
		List<EmployeeDto> employeeDtos = empRepo.findBySalaryCity(salary, city).stream().map(employee -> {
			EmployeeDto employeeDto = mapper.map(employee, EmployeeDto.class);
			employeeDto.setAddressDto(mapper.map(employee.getAddress(), AddressDto.class));
			return employeeDto;
		}).toList();

		if (employeeDtos.isEmpty())
			throw new EmployeeNotFoundException("Employee Not found");

		return employeeDtos;
	}

	@Override
	public List<EmployeeDto> getAllEmployeeRecord() {
		return Arrays.asList(
				new EmployeeDto("Raja", null, "IT", 65000, new AddressDto(null, "Chennai", "Tamil Nadu"),
						LocalDate.of(2022, 3, 10)),
				new EmployeeDto("Priya", null, "HR", 52000, new AddressDto(null, "Bangalore", "Karnataka"),
						LocalDate.of(2021, 7, 5)),
				new EmployeeDto("Arun", null, "Finance", 70000, new AddressDto(null, "Hyderabad", "Telangana"),
						LocalDate.of(2023, 1, 15)),
				new EmployeeDto("Meena", null, "Marketing", 48000, new AddressDto(null, "Pune", "Maharashtra"),
						LocalDate.of(2020, 11, 20)),
				new EmployeeDto("Vikram", null, "IT", 80000, new AddressDto(null, "Delhi", "Delhi"),
						LocalDate.of(2019, 9, 30)),
				new EmployeeDto("Anitha", null, "Sales", 55000, new AddressDto(null, "Kochi", "Kerala"),
						LocalDate.of(2022, 5, 12)),
				new EmployeeDto("Suresh", null, "Operations", 60000, new AddressDto(null, "Chennai", "Tamil Nadu"),
						LocalDate.of(2021, 2, 8)),
				new EmployeeDto("Deepa", null, "IT", 72000, new AddressDto(null, "Mumbai", "Maharashtra"),
						LocalDate.of(2023, 6, 19)),
				new EmployeeDto("Karthik", null, "Support", 45000, new AddressDto(null, "Chennai", "Tamil Nadu"),
						LocalDate.of(2020, 12, 10)),
				new EmployeeDto("Lavanya", null, "Finance", 68000,
						new AddressDto(null, "Visakhapatnam", "Andhra Pradesh"), LocalDate.of(2018, 4, 25)));
	}

	@Override
	public List<EmployeeDto> getByDeptCity(String dept, List<String> citys) throws EmployeeNotFoundException {
		List<EmployeeDto> employeeDtos = empRepo.findByDeptCitys(dept, citys).stream().map(employee -> {
			EmployeeDto employeeDto = mapper.map(employee, EmployeeDto.class);
			employeeDto.setAddressDto(mapper.map(employee.getAddress(), AddressDto.class));
			return employeeDto;
		}).toList();

		if (employeeDtos.isEmpty())
			throw new EmployeeNotFoundException("Employee Not found");

		return employeeDtos;
	}

	@Override
	public List<EmployeeDto> getByJoiningYear(int year) throws EmployeeNotFoundException {
		List<EmployeeDto> employeeDtos = empRepo.findByJoiningYear(year).stream().map(employee -> {
			EmployeeDto employeeDto = mapper.map(employee, EmployeeDto.class);
			employeeDto.setAddressDto(mapper.map(employee.getAddress(), AddressDto.class));
			return employeeDto;
		}).toList();

		if (employeeDtos.isEmpty())
			throw new EmployeeNotFoundException("Employee Not found");

		return employeeDtos;
	}

}
