package com.pos.biblioteca.api_biblioteca.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TestController {

    @GetMapping("/teste")
    public String testEndpoint() {
        return "API está funcionando!";
    }
}