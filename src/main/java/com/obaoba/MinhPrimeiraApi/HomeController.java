package com.obaoba.MinhPrimeiraApi;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HomeController {

    @GetMapping
    public String HelloWord(){
        return "hello word";
    }

    @GetMapping("/testEmployee")
    public Employee EmployeeTest(){
        var empregado = new Employee();
        empregado.name = "kaua";
        return empregado;
    }
}
