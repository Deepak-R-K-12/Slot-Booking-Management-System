package com.slotbooking.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import io.swagger.v3.oas.annotations.Hidden;

@RestController
@Hidden
public class HomeController {

    @GetMapping(value = "/", produces = "text/html")
    public String home() {
        return "<h2>Slot Booking Management API is running</h2>"
             + "<p><a href=\"/swagger-ui/index.html\">Open Swagger UI</a></p>";
    }
}