package com.example.da_clase1.controllers;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.da_clase1.modelo.Cliente;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;


@RestController
@RequestMapping("/clientes")
public class UsuarioController {

    @GetMapping("/crear")
    public Cliente crearCliente() {
        return new Cliente();
    }

    @PostMapping("/crear")
    public Cliente crearCliente(@RequestParam long ci, @RequestParam String nom) {
        return new Cliente(ci, nom);
    }
    


    
}
