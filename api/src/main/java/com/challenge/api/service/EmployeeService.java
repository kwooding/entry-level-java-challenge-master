package com.challenge.api.service;

import com.challenge.api.model.Employee;
import com.challenge.api.model.EmployeeImpl;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import org.springframework.stereotype.Service;

@Service
public class EmployeeService {
    private final List<Employee> employees;

    public EmployeeService() {
        this.employees = generateMockEmployees();
    }
    // returns a list of all employees, this will be a list of employees generated in the generateMockEmployees() method
    public List<Employee> getAllEmployees() {
        return employees;
    }

    // iterates over list of employees and returns the employee matching the UUID given as a parameter
    public Employee getEmployeeByUuid(UUID uuid) {
        for (Employee employee : employees) {
            if (employee.getUuid().equals(uuid)) {
                return employee;
            }
        }
        return null;
    }
    // Generate a new UUID for the employee.
    // Setting contract hire date to currenet time, assuming when an employee is created is the date they are hired
    public Employee createEmployee(Employee employee) {
        employee.setUuid(UUID.randomUUID());
        employee.setContractHireDate(Instant.now());
        employees.add(employee);

        return employee;
    }

    // Generate mock employees for demonstration purposes
    private List<Employee> generateMockEmployees() {
        List<Employee> mockEmployees = new ArrayList<>();
        Employee employee1 = new EmployeeImpl();
        employee1.setUuid(UUID.randomUUID());
        employee1.setFirstName("John");
        employee1.setLastName("Doe");
        employee1.setFullName("John Doe");
        employee1.setSalary(50000);
        employee1.setAge(30);
        employee1.setJobTitle("Software Engineer");
        employee1.setEmail("john.doe@example.com");
        employee1.setContractHireDate(Instant.now());

        mockEmployees.add(employee1);

        Employee employee2 = new EmployeeImpl();
        employee2.setUuid(UUID.randomUUID());
        employee2.setFirstName("Jane");
        employee2.setLastName("Smith");
        employee2.setFullName("Jane Smith");
        employee2.setSalary(60000);
        employee2.setAge(30);
        employee2.setJobTitle("Product Manager");
        employee2.setEmail("jane.smith@example.com");
        employee2.setContractHireDate(Instant.now());

        mockEmployees.add(employee2);

        Employee employee3 = new EmployeeImpl();
        employee3.setUuid(UUID.randomUUID());
        employee3.setFirstName("Bob");
        employee3.setLastName("Johnson");
        employee3.setFullName("Bob Johnson");
        employee3.setSalary(55000);
        employee3.setAge(35);
        employee3.setJobTitle("Sales Associate");
        employee3.setEmail("bob.johnson@example.com");
        employee3.setContractHireDate(Instant.now());

        mockEmployees.add(employee3);

        return mockEmployees;
    }
}
