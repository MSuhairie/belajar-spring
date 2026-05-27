package com.suhairie.belajar_spring;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {
    @GetMapping("/hello")
    public String hello() {
        return "Halo! Ini REST API pertamaku";
    }

    @GetMapping("/sapa")
    public String sapa() {
        return "Selamat datang di Spring Boot!";
    }
}
