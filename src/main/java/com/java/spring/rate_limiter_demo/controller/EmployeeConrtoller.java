package com.java.spring.rate_limiter_demo.controller;


import com.java.spring.rate_limiter_demo.model.Employee;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/employee")
public class EmployeeConrtoller {

    @GetMapping("/getEmployee")
        public ResponseEntity<Employee> getAllEmployees(){

        Employee emp = new Employee(111, "Jiya Brein", 32, "Female", "HR", 2011, 25000.0);

        return new ResponseEntity<Employee>(emp, HttpStatus.OK);


        }
}
