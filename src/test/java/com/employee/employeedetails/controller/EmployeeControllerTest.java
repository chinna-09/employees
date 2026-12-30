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
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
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

        mockMvc.perform(get("/api/employees/getall"))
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

        mockMvc.perform(get("/api/employees/getall"))
                .andExpect(status().isOk())
                .andExpect(content().json("[]"));
    }

    @Test
    void addEmployeeCreatesEmployeeAndReturnsIt() throws Exception {
        Employee savedEmployee = new Employee(
                2L, "Mia", "Chen", "Finance", new BigDecimal("72000.00"));
        when(employeesService.addEmployee(any(Employee.class))).thenReturn(savedEmployee);

        mockMvc.perform(post("/api/employees/create")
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

    @Test
    void getEmployeeByIdReturnsEmployee() throws Exception {
        Employee employee = new Employee(
                1L, "Ava", "Patel", "Engineering", new BigDecimal("85000.50"));
        when(employeesService.getEmployeeById(1L)).thenReturn(employee);

        mockMvc.perform(get("/api/employees/getById/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.empId").value(1))
                .andExpect(jsonPath("$.firstName").value("Ava"));
    }

    @Test
    void updateEmployeeReturnsUpdatedEmployee() throws Exception {
        Employee updatedEmployee = new Employee(
                1L, "Ava", "Patel", "Finance", new BigDecimal("90000.00"));
        when(employeesService.updateEmployee(eq(1L), any(Employee.class))).thenReturn(updatedEmployee);

        mockMvc.perform(put("/api/employees/update/1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                  "firstName": "Ava",
                                  "lastName": "Patel",
                                  "department": "Finance",
                                  "salary": 90000.00
                                }
                                """))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.empId").value(1))
                .andExpect(jsonPath("$.department").value("Finance"))
                .andExpect(jsonPath("$.salary").value(90000.0));
    }

    @Test
    void deleteEmployeeReturnsNoContent() throws Exception {
        mockMvc.perform(delete("/api/employees/delete/1"))
                .andExpect(status().isNoContent());

        verify(employeesService).deleteEmployeeById(1L);
    }
}
