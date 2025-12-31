package com.salon.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HomeController {

    @GetMapping("/salon")
    public String homeControllerHandler(){
        return "Salon microservice for salon booking system";
    }

}
