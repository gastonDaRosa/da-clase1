package com.example.da_clase1.controllers;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.da_clase1.modelo.Cliente;

import java.util.ArrayList;
import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;


@RestController
@RequestMapping("/clientes")
public class UsuarioController {

    private List<Cliente> clientesAgregados = new ArrayList();

    @GetMapping("/crear")
    public Cliente crearCliente() {
        return new Cliente();
    }

    @GetMapping("/listarClientes")
    public List<Cliente> listarCliente() {
        return this.clientesAgregados;
    }

    @PostMapping("/crear")
    public Cliente crearCliente(@RequestParam long ci, @RequestParam String nom) {
        Cliente agregar = new Cliente(ci, nom); 
        clientesAgregados.add(agregar);
        return agregar;
    }
    


    
}
