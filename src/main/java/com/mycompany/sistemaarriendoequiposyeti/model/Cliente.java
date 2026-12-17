package com.mycompany.sistemaarriendoequiposyeti.model;

public class Cliente {
    private int id;
    private String rut;
    private String nombreCompleto;
    private String telefono;

    public Cliente(String rut, String nombreCompleto, String telefono) {
        setRut(rut);
        setNombreCompleto(nombreCompleto);
        setTelefono(telefono);
    }

    public Cliente(int id, String rut, String nombreCompleto, String telefono) {
        this(rut, nombreCompleto, telefono);
        setId(id);
    }

    public int getId() { return id; }
    public void setId(int id) {
        if (id < 0) throw new IllegalArgumentException("El identificador de cliente no puede ser negativo.");
        this.id = id;
    }
    public String getRut() { return rut; }
    public void setRut(String rut) {
        if (rut == null || !rut.trim().matches("\\d{8}")) {
            throw new IllegalArgumentException(
                    "El RUT debe contener exactamente 8 dígitos."
            );
        }

        this.rut = rut.trim();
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
