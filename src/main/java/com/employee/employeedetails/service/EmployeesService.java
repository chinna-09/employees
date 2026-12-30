package com.employee.employeedetails.service;

import com.employee.employeedetails.entity.Employee;

import java.util.List;

public interface EmployeesService {

    List<Employee> getAllEmployees();

    Employee addEmployee(Employee employee);

    Employee updateEmployee(Long empId, Employee employee);

    Employee getEmployeeById(Long empId);

    void deleteEmployeeById(Long empId);
}
