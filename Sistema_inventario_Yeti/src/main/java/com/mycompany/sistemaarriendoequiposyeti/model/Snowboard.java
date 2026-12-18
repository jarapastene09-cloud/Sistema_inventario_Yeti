package com.mycompany.sistemaarriendoequiposyeti.model;

public class Snowboard extends Equipo {
    public static final String TIPO = "Snowboard";
    private String tipoSnowboard;
    private boolean incluyeMunequeras;
    public Snowboard(String codigo, String marca, String modelo, boolean incluyeCasco, String tipoSnowboard, boolean incluyeMunequeras, EstadoEquipo estado, Cliente cliente) {
        super(codigo, marca, modelo, incluyeCasco, estado, cliente);
        setTipoSnowboard(tipoSnowboard);
        setIncluyeMunequeras(incluyeMunequeras);
    }
    public String getTipoSnowboard() { return tipoSnowboard; }
    public void setTipoSnowboard(String tipoSnowboard) {
        if (!"All-Mountain".equals(tipoSnowboard) && !"Freestyle".equals(tipoSnowboard)) throw new IllegalArgumentException("El tipo de snowboard debe ser All-Mountain o Freestyle.");
        this.tipoSnowboard = tipoSnowboard;
    }
    public boolean isIncluyeMunequeras() { return incluyeMunequeras; }
    public void setIncluyeMunequeras(boolean incluyeMunequeras) { this.incluyeMunequeras = incluyeMunequeras; }
    @Override
    public String getTipo() { return TIPO; }
    @Override
    public double calcularCostoDiario() { return 25000 + (incluyeMunequeras ? 5000 : 0); }
}


