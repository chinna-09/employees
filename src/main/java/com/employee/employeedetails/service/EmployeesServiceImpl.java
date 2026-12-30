package com.employee.employeedetails.service;

import com.employee.employeedetails.entity.Employee;
import com.employee.employeedetails.repo.EmployeesRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmployeesServiceImpl implements EmployeesService {

    private final EmployeesRepository employeesRepository;

    public EmployeesServiceImpl(EmployeesRepository employeesRepository) {
        this.employeesRepository = employeesRepository;
    }

    @Override
    public List<Employee> getAllEmployees() {
        return employeesRepository.findAll();
    }

    @Override
    public Employee addEmployee(Employee employee) {
        return employeesRepository.save(employee);
    }
}
