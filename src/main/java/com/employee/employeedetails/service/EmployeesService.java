package com.employee.employeedetails.service;

import com.employee.employeedetails.entity.Employee;

import java.util.List;

public interface EmployeesService {

    List<Employee> getAllEmployees();

    Employee addEmployee(Employee employee);
}
