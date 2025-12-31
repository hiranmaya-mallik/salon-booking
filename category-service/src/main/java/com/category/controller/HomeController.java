package com.category.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HomeController {

    @GetMapping("/category")
    public String homeControllerHandler(){
        return "Category microservice for salon booking system";
    }

}
