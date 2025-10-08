package org.example;

import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import java.util.Arrays;
import java.util.List;

import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(EmployeeController.class)
public class EmployeeControllerTest {
    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private EmployeeService employeeService;

    @Test
    void testGetEmployeeById_ReturnsJson() throws Exception {
        Employee emp = new Employee(1L, "John Doe", "IT");
        when(employeeService.getEmployeeById(1L)).thenReturn(emp);
        mockMvc.perform(get("/employees/1"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON))
            .andExpect(jsonPath("$.id").value(1))
            .andExpect(jsonPath("$.name").value("John Doe"))
            .andExpect(jsonPath("$.department").value("IT"));
    }

    @Test
    void testGetEmployeeById_NotFound() throws Exception {
        when(employeeService.getEmployeeById(2L)).thenThrow(new RuntimeException("Employee not found"));
        mockMvc.perform(get("/employees/2"))
            .andExpect(status().isNotFound());
    }

    @Test
    void testGetEmployeesByDepartment_ReturnsListJson() throws Exception {
        List<Employee> employees = Arrays.asList(
            new Employee(1L, "John Doe", "IT"),
            new Employee(2L, "Jane Smith", "IT")
        );
        when(employeeService.getEmployeesByDepartment("IT")).thenReturn(employees);
        mockMvc.perform(get("/employees/department/IT"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON))
            .andExpect(jsonPath("$[0].id").value(1))
            .andExpect(jsonPath("$[0].name").value("John Doe"))
            .andExpect(jsonPath("$[1].id").value(2))
            .andExpect(jsonPath("$[1].name").value("Jane Smith"));
    }
}

