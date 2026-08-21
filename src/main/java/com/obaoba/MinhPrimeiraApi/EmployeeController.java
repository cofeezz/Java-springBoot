package com.obaoba.MinhPrimeiraApi;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController

@RestController
public class EmployeeController {

    private EmployeeRepository repository;

    public EmployeeController(EmployeeRepository repository){
        this.repository = repository;
    }

    @GetMapping("/employee")
    public List<Employee> GetAll(){
        return repository.findAll()();
    }
}
