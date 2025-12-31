package com.booking.controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/booking")
public class HomeController {

    @PostMapping
    public String homeControllerService(){
        return "booking microservice for salon booking system";
    }
}
