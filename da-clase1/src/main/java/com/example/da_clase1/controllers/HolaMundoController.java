package com.example.da_clase1.controllers;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestParam;


@RestController
public class HolaMundoController {

    @GetMapping("/")
    public String getMethodName() {
        return "new String() hello worlds controller";
    }

    @GetMapping("/2")
    public String getMethodName2() {
        return " controller 2 hello worlds";
    }

    @GetMapping("/este")
    public String getMethodName(@RequestParam String param, @RequestParam String param1) {
        return new String(param) + " este param y el otro " + param1;
    }
    

}
