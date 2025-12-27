package org.example.employees.controller;

import io.micrometer.tracing.Tracer;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.employees.entity.Employee;
import org.example.employees.service.EmployeeService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RestController
@RequestMapping("/api/v1/employees")
@RequiredArgsConstructor
public class EmployeeController {
    private final EmployeeService employeeService;
    private final Tracer tracer;

    @GetMapping
    public ResponseEntity<List<Employee>> getEmployees(@RequestParam(required = false) String name) {
        String traceId = tracer.currentSpan().context().traceId();
        log.info("Searching employees with name: {}, traceId: {}", name, traceId);
        List<Employee> employees =  employeeService.findByName(name);
        log.info("Found {} employees", employees.size());
        return ResponseEntity.ok(employees);
    }

    @PostMapping
    public ResponseEntity<Employee> createEmployee(@RequestBody Employee employee) {
        log.info("Creating employee: {}", employee);
        return ResponseEntity.ok(employeeService.save(employee));
    }
}
