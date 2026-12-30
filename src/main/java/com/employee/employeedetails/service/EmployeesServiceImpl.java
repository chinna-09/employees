package com.employee.employeedetails.service;

import com.employee.employeedetails.entity.Employee;
import com.employee.employeedetails.repo.EmployeesRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.NoSuchElementException;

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

    @Override
    public Employee updateEmployee(Long empId, Employee employee) {
        Employee existingEmployee = findEmployeeOrThrow(empId);
        existingEmployee.setFirstName(employee.getFirstName());
        existingEmployee.setLastName(employee.getLastName());
        existingEmployee.setDepartment(employee.getDepartment());
        existingEmployee.setSalary(employee.getSalary());
        return employeesRepository.save(existingEmployee);
    }

    @Override
    public Employee getEmployeeById(Long empId) {
        return findEmployeeOrThrow(empId);
    }

    @Override
    public void deleteEmployeeById(Long empId) {
        employeesRepository.delete(findEmployeeOrThrow(empId));
    }

    private Employee findEmployeeOrThrow(Long empId) {
        return employeesRepository.findById(empId)
                .orElseThrow(() -> new NoSuchElementException("Employee not found with id: " + empId));
    }
}
