package com.mycompany.sistemaarriendoequiposyeti.model;

public class Esqui extends Equipo {
    public static final String TIPO = "Esqui";
    private String tipoEsqui;
    private boolean incluyeGuantes;
    public Esqui(String codigo, String marca, String modelo, boolean incluyeCasco, String tipoEsqui, boolean incluyeGuantes, EstadoEquipo estado, Cliente cliente) {
        super(codigo, marca, modelo, incluyeCasco, estado, cliente);
        setTipoEsqui(tipoEsqui);
        setIncluyeGuantes(incluyeGuantes);
    }
    public String getTipoEsqui() { return tipoEsqui; }
    public void setTipoEsqui(String tipoEsqui) {
        if (!"Estándar".equals(tipoEsqui) && !"Performance".equals(tipoEsqui)) throw new IllegalArgumentException("El tipo de esqui debe ser Estándar o Performance.");
        this.tipoEsqui = tipoEsqui;
    }
    public boolean isIncluyeGuantes() { return incluyeGuantes; }
    public void setIncluyeGuantes(boolean incluyeGuantes) { this.incluyeGuantes = incluyeGuantes; }
    @Override
    public String getTipo() { return TIPO; }
    @Override
    public double calcularCostoDiario() { return 20000 + (incluyeGuantes ? 6000 : 0); }
}
