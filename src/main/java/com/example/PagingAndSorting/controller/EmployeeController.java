package com.example.PagingAndSorting.controller;

import com.example.PagingAndSorting.Entity.EmployeeEntity;
import com.example.PagingAndSorting.Service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/employees")
public class EmployeeController {

    @Autowired
    private EmployeeService employeeService;

    @GetMapping
    public ResponseEntity<List<EmployeeEntity>> getEmployees(
                    @RequestParam(defaultValue = "0")Integer pageNo,
                    @RequestParam(defaultValue = "10")Integer pageSize,
                    @RequestParam(defaultValue = "id")String sortBy
                ){
        return ResponseEntity.ok(employeeService.getAllEmployees(pageNo,pageSize, sortBy));
    }
}
