package com.mycompany.sistemaarriendoequiposyeti.model;

public enum EstadoEquipo {
    DISPONIBLE("Disponible"),
    ARRENDADO("Arrendado"),
    DEVUELTO("Devuelto");

    private final String etiqueta;

    EstadoEquipo(String etiqueta) {
        this.etiqueta = etiqueta;
    }

    public String getEtiqueta() {
        return etiqueta;
    }

    public static EstadoEquipo desdeEtiqueta(String etiqueta) {
        for (EstadoEquipo estado : values()) {
            if (estado.etiqueta.equalsIgnoreCase(etiqueta)) {
                return estado;
            }
        }
        throw new IllegalArgumentException("El estado seleccionado no es válido.");
    }
}
