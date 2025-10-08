package org.example;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class EmployeeServiceTest {
    @Mock
    private EmployeeRepository employeeRepository;

    @InjectMocks
    private EmployeeService employeeService;

    @Test
    void testGetEmployeeById_ReturnsEmployee() {
        Employee emp = new Employee(1L, "John Doe", "IT");
        when(employeeRepository.findById(1L)).thenReturn(Optional.of(emp));
        Employee result = employeeService.getEmployeeById(1L);
        assertEquals(emp.getId(), result.getId());
        assertEquals(emp.getName(), result.getName());
        assertEquals(emp.getDepartment(), result.getDepartment());
    }

    @Test
    void testGetEmployeeById_ThrowsException() {
        when(employeeRepository.findById(2L)).thenReturn(Optional.empty());
        assertThrows(RuntimeException.class, () -> employeeService.getEmployeeById(2L));
    }

    @Test
    void testGetEmployeesByDepartment_ReturnsList() {
        List<Employee> employees = Arrays.asList(
            new Employee(1L, "John Doe", "IT"),
            new Employee(2L, "Jane Smith", "IT")
        );
        when(employeeRepository.findByDepartment("IT")).thenReturn(employees);
        List<Employee> result = employeeService.getEmployeesByDepartment("IT");
        assertEquals(2, result.size());
        assertEquals("John Doe", result.get(0).getName());
        assertEquals("Jane Smith", result.get(1).getName());
    }
}

