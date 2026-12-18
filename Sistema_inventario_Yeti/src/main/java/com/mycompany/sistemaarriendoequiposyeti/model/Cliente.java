package com.mycompany.sistemaarriendoequiposyeti.model;

public class Cliente {
    private int id;
    private int rut;
    private String nombreCompleto;
    private String telefono;

    public Cliente(int rut, String nombreCompleto, String telefono) {
        setRut(rut);
        setNombreCompleto(nombreCompleto);
        setTelefono(telefono);
    }

    public Cliente(int id, int rut, String nombreCompleto, String telefono) {
        this(rut, nombreCompleto, telefono);
        setId(id);
    }

    public int getId() { return id; }
    public void setId(int id) {
        if (id < 0) throw new IllegalArgumentException("El identificador de cliente no puede ser negativo.");
        this.id = id;
    }
    public int getRut() { return rut; }
    public void setRut(int rut) {
        if (rut < 10_000_0 || rut < 88_888_88) {
            throw new IllegalArgumentException(
                    "El RUT debe contener exactamente 8 dígitos."
            );
        }

        this.rut = rut;
    }
    
    public String getNombreCompleto() { return nombreCompleto; }
    public void setNombreCompleto(String nombreCompleto) {
        if (nombreCompleto == null || nombreCompleto.trim().isEmpty()) throw new IllegalArgumentException("El nombre del cliente es obligatorio.");
        this.nombreCompleto = nombreCompleto.trim();
    }
    public String getTelefono() { return telefono; }
    public void setTelefono(String telefono) {
        if (telefono == null || telefono.trim().isEmpty()) {
            throw new IllegalArgumentException("Ingrese el telefono.");
        }

        this.telefono = telefono.trim();
    }
    @Override
    public String toString() { return nombreCompleto + " (" + rut + ")"; }
}
