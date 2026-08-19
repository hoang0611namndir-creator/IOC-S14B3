package com.example.jwtdemo.controller;

import com.example.jwtdemo.dto.Employee;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1/employees")
public class EmployeeController {

    @GetMapping
    public ResponseEntity<List<Employee>> getAllEmployees() {
        List<Employee> employees = List.of(
                new Employee(1L, "Nguyen Van A", "anguyen@example.com", "Engineering"),
                new Employee(2L, "Tran Thi B", "btran@example.com", "Human Resources"),
                new Employee(3L, "Le Van C", "cle@example.com", "Marketing")
        );
        return ResponseEntity.ok(employees);
    }
}
