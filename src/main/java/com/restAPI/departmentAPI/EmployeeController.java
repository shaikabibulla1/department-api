package com.restAPI.departmentAPI;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/employees")
public class EmployeeController {
    
    @Autowired
    private JDBCDemo jdbcDemo;
    
    @GetMapping
    public String getAllEmployees() {
        jdbcDemo.selectAllEmployees();
        return "Employees retrieved. Check logs.";
    }
    
    @GetMapping("/{id}")
    public String getEmployeeById(@PathVariable int id) {
        jdbcDemo.selectEmployeeById(id);
        return "Employee retrieved. Check logs.";
    }
    
    @PostMapping
    public String createEmployee(
            @RequestParam int id,
            @RequestParam String name,
            @RequestParam String city) {
        jdbcDemo.insertEmployee(id, name, city);
        return "Employee created successfully!";
    }
    
    @PutMapping("/{id}")
    public String updateEmployee(
            @PathVariable int id,
            @RequestParam String city) {
        jdbcDemo.updateEmployee(id, city);
        return "Employee updated successfully!";
    }
    
    @DeleteMapping("/{id}")
    public String deleteEmployee(@PathVariable int id) {
        jdbcDemo.deleteEmployee(id);
        return "Employee deleted successfully!";
    }
}
