package com.employeeapp.repo;

import java.util.List;

import org.springframework.data.domain.Sort.Order;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.NativeQuery;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.util.Streamable;

import com.employeeapp.model.Employee;

public interface EmployeeRepo extends JpaRepository<Employee, Integer> {

	List<Employee> findByDepartment(String dept);
	
	List<Employee> findByAddressCity(String city);
	
	@Query("FROM Employee e INNER JOIN e.address a WHERE e.department = ?1 and a.city = ?2")
	List<Employee> findByDeptCity(String dept, String city);

	@Query("FROM Employee e INNER JOIN e.address a WHERE e.salary < ?1 and a.city = ?2")
	List<Employee> findBySalaryCity(double salary, String city);

	@Query("FROM Employee e INNER JOIN e.address a WHERE e.department = ?1 and a.city IN ?2")
	List<Employee> findByDeptCitys(String dept, List<String> citys);

	@Query("FROM Employee e WHERE YEAR(e.joiningDate) = ?1")
	List<Employee> findByJoiningYear(int year);

	

}
