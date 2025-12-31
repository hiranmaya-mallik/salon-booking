package com.service.controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/services")
public class HomeController {

    @PostMapping
    public String homeControllerServices(){
        return "service-offering microservice for salon booking system";
    }
}
