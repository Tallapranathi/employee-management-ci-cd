
package com.example.employee;

import org.springframework.web.bind.annotation.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.Map;

@RestController
@RequestMapping("/employees")
public class EmployeeController {

    private final Map<Long, Employee> employeeMap =
            new ConcurrentHashMap<>();

    // Get all employees
    @GetMapping
    public Map<Long, Employee> getAllEmployees() {
        return employeeMap;
    }

    // Create employee
    @PostMapping
    public Employee createEmployee(@RequestBody Employee employee) {
        employeeMap.put(employee.id(), employee);
        return employee;
    }

    // Get employee by ID
    @GetMapping("/{id}")
    public Employee getEmployee(@PathVariable Long id) {
        return employeeMap.get(id);
    }

    // Update employee
    @PutMapping("/{id}")
    public Employee updateEmployee(
            @PathVariable Long id,
            @RequestBody Employee updatedEmployee) {
        employeeMap.put(id, updatedEmployee);
        return updatedEmployee;
    }

    // Delete employee
    @DeleteMapping("/{id}")
    public void deleteEmployee(@PathVariable Long id) {
        employeeMap.remove(id);
    }
}
