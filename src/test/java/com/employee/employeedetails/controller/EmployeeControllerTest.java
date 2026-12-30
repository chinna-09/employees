package com.employee.employeedetails.controller;

import com.employee.employeedetails.entity.Employee;
import com.employee.employeedetails.service.EmployeesService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.math.BigDecimal;
import java.util.List;

import static org.hamcrest.Matchers.hasSize;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(EmployeeController.class)
class EmployeeControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private EmployeesService employeesService;

    @Test
    void getAllEmployeesReturnsEmployeesAsJson() throws Exception {
        Employee employee = new Employee(
                1L, "Ava", "Patel", "Engineering", new BigDecimal("85000.50"));
        when(employeesService.getAllEmployees()).thenReturn(List.of(employee));

        mockMvc.perform(get("/api/employees"))
                .andExpect(status().isOk())
                .andExpect(content().contentTypeCompatibleWith(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$", hasSize(1)))
                .andExpect(jsonPath("$[0].empId").value(1))
                .andExpect(jsonPath("$[0].firstName").value("Ava"))
                .andExpect(jsonPath("$[0].lastName").value("Patel"))
                .andExpect(jsonPath("$[0].department").value("Engineering"))
                .andExpect(jsonPath("$[0].salary").value(85000.5));
    }

    @Test
    void getAllEmployeesReturnsEmptyArrayWhenNoEmployeesExist() throws Exception {
        when(employeesService.getAllEmployees()).thenReturn(List.of());

        mockMvc.perform(get("/api/employees"))
                .andExpect(status().isOk())
                .andExpect(content().json("[]"));
    }

    @Test
    void addEmployeeCreatesEmployeeAndReturnsIt() throws Exception {
        Employee savedEmployee = new Employee(
                2L, "Mia", "Chen", "Finance", new BigDecimal("72000.00"));
        when(employeesService.addEmployee(any(Employee.class))).thenReturn(savedEmployee);

        mockMvc.perform(post("/api/employees")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                  "firstName": "Mia",
                                  "lastName": "Chen",
                                  "department": "Finance",
                                  "salary": 72000.00
                                }
                                """))
                .andExpect(status().isCreated())
                .andExpect(content().contentTypeCompatibleWith(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.empId").value(2))
                .andExpect(jsonPath("$.firstName").value("Mia"))
                .andExpect(jsonPath("$.lastName").value("Chen"))
                .andExpect(jsonPath("$.department").value("Finance"))
                .andExpect(jsonPath("$.salary").value(72000.0));
    }
}
