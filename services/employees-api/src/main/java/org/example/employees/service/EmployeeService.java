package org.example.employees.service;

import lombok.RequiredArgsConstructor;
import org.example.employees.entity.Employee;
import org.example.employees.repository.EmployeeRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class EmployeeService {
    private final EmployeeRepository employeeRepository;

    public List<Employee> findByName(String name) {
        List<Employee> employees;
        if (name != null && !name.isEmpty()) {
            employees = employeeRepository.findByNameContainingIgnoreCase(name);
        } else {
            employees = employeeRepository.findAll();
        }
        return employees;
    }

    public Employee save(Employee employee) {
        return employeeRepository.save(employee);
    }
}
