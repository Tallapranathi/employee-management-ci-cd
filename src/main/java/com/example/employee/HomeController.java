
package com.example.employee;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HomeController {

    @GetMapping("/")
    public String home() {
        return "Employee Management Application is Running Successfully!";
    }

    @GetMapping("/health")
    public String health() {
        return "Application Status: UP";
    }
}
