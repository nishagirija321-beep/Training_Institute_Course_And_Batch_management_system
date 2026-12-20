package com.training.institute.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class SpaController {
    @GetMapping(value = {"/", "/dashboard", "/courses", "/trainers", "/students", "/batches", "/enrolments"})
    public String forwardToAngular() {
        return "forward:/index.html";
    }
}
