package com.ninjaone.dundie_awards.controller;


import com.ninjaone.dundie_awards.model.Employee;
import com.ninjaone.dundie_awards.repository.ActivityRepository;
import com.ninjaone.dundie_awards.repository.EmployeeRepository;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.Optional;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

// Correct import for jsonPath in MockMvc tests:
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(EmployeeController.class)
@DisplayName("Employee Controller Rest API Tests")
public class EmployeeControllerTests {
    //Set Up Fake Objects/Data and set up the mock MVC

    @Autowired
    MockMvc mockMvc;

    @MockBean
    EmployeeRepository employeeRepository;

    @MockBean
    ActivityRepository activityRepository;

    private static final String url = "/employee";

    // Fake Objects
    private final Employee employee = new Employee("Michael", "Schott", null);

    private final Long employeeID   = 1L;

    @Test
    public void deleteEmployeeSuccess() throws Exception {
        employee.setId(employeeID);
        when(employeeRepository.findById(employeeID)).thenReturn(Optional.of(employee));

        doNothing().when(employeeRepository).delete(any(Employee.class));

        mockMvc.perform(delete(url + "/{id}", employeeID)
                .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.deleted").value(true));

        // 3. Verify (Ensure methods were called correctly)
        // Verify that findById was called once with the correct ID
        verify(employeeRepository, times(1)).findById(employeeID);
        // Verify that the delete method was called exactly once
        verify(employeeRepository, times(1)).delete(employee);
    }
}
