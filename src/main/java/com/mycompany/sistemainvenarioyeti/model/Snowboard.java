/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.sistemainvenarioyeti.model;

/**
 *
 * @author Notebook
 */
public class Snowboard extends Equipos{
    
    public static final String TIPO = "Snowboard";
    private static final double PRECIO_BASE = 30000;
    private static final double INCLUYE_CASCO = 10000;
    
    private String talla;
    private String tipo; 

    public Snowboard(String talla, String tipo, int id, String código, String marca, String modelo, int stock, Boolean estado, Boolean incluyeCasco) {
        super(id, código, marca, modelo, stock, estado, incluyeCasco);
        this.talla = talla;
        this.tipo = tipo;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public String getTalla() {
        return talla;
    }

    public void setTalla(String talla) {
        this.talla = talla;
    }
    
  
    
}
