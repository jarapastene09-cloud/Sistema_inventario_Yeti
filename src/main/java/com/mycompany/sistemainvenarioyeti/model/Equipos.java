/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.sistemainvenarioyeti.model;

/**
 *
 * @author Notebook
 */
public class Equipos {
    
    private int id;
    private String codigo;  
    private String marca; 
    private String modelo; 
    private int stock; 
    private Boolean estado;
    private Boolean incluyeCasco;

    public Equipos(int id, String codigo, String marca, String modelo, int stock, Boolean estado, Boolean incluyeCasco) {
        this.id = id;
        this.codigo = codigo;
        this.marca = marca;
        this.modelo = modelo;
        this.stock = stock;
        this.estado = estado;
        this.incluyeCasco = incluyeCasco;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }

    public Boolean getEstado() {
        return estado;
    }

    public void setEstado(Boolean estado) {
        this.estado = estado;
    }

    public Boolean getIncluyeCasco() {
        return incluyeCasco;
    }

    public void setIncluyeCasco(Boolean incluyeCasco) {
        this.incluyeCasco = incluyeCasco;
    }

    
    
    
}
