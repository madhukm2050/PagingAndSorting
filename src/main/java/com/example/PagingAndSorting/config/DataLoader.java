package com.example.PagingAndSorting.config;

import com.example.PagingAndSorting.Entity.EmployeeEntity;
import com.example.PagingAndSorting.Repository.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataLoader implements CommandLineRunner {

    @Autowired
    private EmployeeRepository employeeRepository;


    @Override
    public void run(String... args) throws Exception {
        for (int i = 1; i <= 100; i++) {
            EmployeeEntity emp = new EmployeeEntity();
            emp.setFirstName("FirstName" + i);
            emp.setLastName("LastName" + i);
            emp.setEmail("employee" + i + "@example.com");

            employeeRepository.save(emp);
        }
    }
}
