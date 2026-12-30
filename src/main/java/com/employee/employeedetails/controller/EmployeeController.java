package com.employee.employeedetails.controller;

import com.employee.employeedetails.entity.Employee;
import com.employee.employeedetails.service.EmployeesService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/employees")
public class EmployeeController {

    private final EmployeesService employeesService;

    public EmployeeController(EmployeesService employeesService) {
        this.employeesService = employeesService;
    }

    @GetMapping("/getall")
    public List<Employee> getAllEmployees() {
        return employeesService.getAllEmployees();
    }

    @PostMapping("/create")
    @ResponseStatus(HttpStatus.CREATED)
    public Employee addEmployee(@RequestBody Employee employee) {
        return employeesService.addEmployee(employee);
    }

    @GetMapping("/getById/{empId}")
    public Employee getEmployeeById(@PathVariable Long empId) {
        return employeesService.getEmployeeById(empId);
    }

    @PutMapping("/update/{empId}")
    public Employee updateEmployee(@PathVariable Long empId, @RequestBody Employee employee) {
        return employeesService.updateEmployee(empId, employee);
    }

    @DeleteMapping("/delete/{empId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteEmployeeById(@PathVariable Long empId) {
        employeesService.deleteEmployeeById(empId);
    }

}
