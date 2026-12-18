package com.mycompany.sistemaarriendoequiposyeti.model;

public interface Arrendable {
    void actualizarEquipo(String marca, String modelo, boolean incluyeCasco);
    boolean validarDisponibilidad();
    double calcularCostoDiario();
    void registrarArriendo();
    void registrarDevolucion();
    String obtenerDetalle();
}
