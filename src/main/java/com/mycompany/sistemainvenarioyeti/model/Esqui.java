/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.sistemainvenarioyeti.model;

/**
 *
 * @author Notebook
 */
public class Esqui extends Equipos{
    
    public static final String TIPO = "Esqui";
    private static final double PRECIO_BASE = 28000;
    private static final double INCLUYE_CASCO = 10000;

    
    private String tipo;
    private String gama;
    private Boolean incluyeBastones;

    public Esqui(String tipo, String gama, Boolean incluyeBastones, int id, String codigo, String marca, String modelo, int stock, Boolean estado, Boolean incluyeCasco) {
        super(id, codigo, marca, modelo, stock, estado, incluyeCasco);
        this.tipo = tipo;
        this.gama = gama;
        this.incluyeBastones = incluyeBastones;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public String getGama() {
        return gama;
    }

    public void setGama(String gama) {
        this.gama = gama;
    }

    public Boolean getIncluyeBastones() {
        return incluyeBastones;
    }

    public void setIncluyeBastones(Boolean incluyeBastones) {
        this.incluyeBastones = incluyeBastones;
    }

    
    
    
    
}
