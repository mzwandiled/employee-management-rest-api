package com.example.employee_management.service;

import java.util.List;

import com.example.employee_management.entity.Employee;

public interface EmployeeService {
    Employee createEmployee(Employee employee);
    List<Employee> getAllEmployees();
    Employee getEmployeeById(Long id);
    Employee updatEmployee(Long id, Employee employee);
    void deleteEmployee(Long id);

}
