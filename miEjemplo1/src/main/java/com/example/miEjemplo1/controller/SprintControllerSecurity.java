package com.example.miEjemplo1.controller;


import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class SprintControllerSecurity {

    @RequestMapping("/")
    public String sayHello(){
        return "HOLA MUNDO";

    }

}
