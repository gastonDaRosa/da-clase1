package com.example.da_clase1.modelo;

import java.util.Date;

public class Cliente {
    private long cedula;
    private String nombre;
    private Date fechaCreacion;


    public Cliente(long ci, String nom){
        this.cedula = ci;
        this.nombre = nom;
        this.fechaCreacion = new Date();
    }
    public Cliente(){
    }

    public String getNombre(){
        return this.nombre;
    }
    public long getCedula() {
        return this.cedula;
    }
    public Date getFechaCreacion(){
        return this.fechaCreacion;
    }

    public void setNombre(String nom){
        this.nombre = nom;
    }
    public void setCedula(long ci){
        this.cedula = ci;
    }
    




}
