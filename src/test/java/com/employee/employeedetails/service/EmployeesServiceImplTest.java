package com.employee.employeedetails.service;

import com.employee.employeedetails.entity.Employee;
import com.employee.employeedetails.repo.EmployeesRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.NoSuchElementException;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class EmployeesServiceImplTest {

    @Mock
    private EmployeesRepository employeesRepository;

    @InjectMocks
    private EmployeesServiceImpl employeesService;

    @Test
    void getEmployeeByIdReturnsEmployee() {
        Employee employee = new Employee(1L, "Ava", "Patel", "Engineering", new BigDecimal("85000.50"));
        when(employeesRepository.findById(1L)).thenReturn(Optional.of(employee));

        Employee result = employeesService.getEmployeeById(1L);

        assertSame(employee, result);
    }

    @Test
    void updateEmployeeUpdatesExistingEmployee() {
        Employee existingEmployee = new Employee(1L, "Ava", "Patel", "Engineering", new BigDecimal("85000.50"));
        Employee updates = new Employee(null, "Mia", "Chen", "Finance", new BigDecimal("72000.00"));
        when(employeesRepository.findById(1L)).thenReturn(Optional.of(existingEmployee));
        when(employeesRepository.save(existingEmployee)).thenReturn(existingEmployee);

        Employee result = employeesService.updateEmployee(1L, updates);

        assertSame(existingEmployee, result);
        assertEquals(1L, result.getEmpId());
        assertEquals("Mia", result.getFirstName());
        assertEquals("Chen", result.getLastName());
        assertEquals("Finance", result.getDepartment());
        assertEquals(new BigDecimal("72000.00"), result.getSalary());
        verify(employeesRepository).save(existingEmployee);
    }

    @Test
    void deleteEmployeeByIdDeletesExistingEmployee() {
        Employee employee = new Employee(1L, "Ava", "Patel", "Engineering", new BigDecimal("85000.50"));
        when(employeesRepository.findById(1L)).thenReturn(Optional.of(employee));

        employeesService.deleteEmployeeById(1L);

        verify(employeesRepository).delete(employee);
    }

    @Test
    void operationsThrowWhenEmployeeDoesNotExist() {
        when(employeesRepository.findById(1L)).thenReturn(Optional.empty());

        assertThrows(NoSuchElementException.class, () -> employeesService.getEmployeeById(1L));
        assertThrows(NoSuchElementException.class,
                () -> employeesService.updateEmployee(1L, new Employee()));
        assertThrows(NoSuchElementException.class, () -> employeesService.deleteEmployeeById(1L));
    }
}
