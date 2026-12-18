package com.mycompany.sistemaarriendoequiposyeti.model;

public abstract class Equipo implements Arrendable {
    private int id;
    private final String codigo;
    private String marca;
    private String modelo;
    private boolean incluyeCasco;
    private EstadoEquipo estado;
    private Cliente cliente;

    protected Equipo(String codigo, String marca, String modelo, boolean incluyeCasco, EstadoEquipo estado, Cliente cliente) {
        if (codigo == null || !codigo.trim().toUpperCase().matches("[A-Z]{2}\\d{3}")) throw new IllegalArgumentException("El código debe tener dos letras mayúsculas y tres dígitos, por ejemplo EQ101.");
        this.codigo = codigo.trim().toUpperCase();
        actualizarEquipo(marca, modelo, incluyeCasco);
        setEstado(estado);
        setCliente(cliente);
    }
    public int getId() { return id; }
    public void setId(int id) { if (id < 0) throw new IllegalArgumentException("El identificador no puede ser negativo."); this.id = id; }
    public String getCodigo() { return codigo; }
    public String getMarca() { return marca; }
    public void setMarca(String marca) { actualizarEquipo(marca, modelo, incluyeCasco); }
    public String getModelo() { return modelo; }
    public void setModelo(String modelo) { actualizarEquipo(marca, modelo, incluyeCasco); }
    public boolean isIncluyeCasco() { return incluyeCasco; }
    public EstadoEquipo getEstado() { return estado; }
    public Cliente getCliente() { return cliente; }
    public void setEstado(EstadoEquipo estado) { if (estado == null) throw new IllegalArgumentException("Selecciona un estado válido."); this.estado = estado; }
    public void setCliente(Cliente cliente) { if (cliente == null) throw new IllegalArgumentException("Debes asociar un cliente."); this.cliente = cliente; }
    @Override
    public void actualizarEquipo(String marca, String modelo, boolean incluyeCasco) {
        if (marca == null || marca.trim().isEmpty()) throw new IllegalArgumentException("La marca es obligatoria.");
        if (modelo == null || modelo.trim().isEmpty()) throw new IllegalArgumentException("El modelo es obligatorio.");
        this.marca = marca.trim();
        this.modelo = modelo.trim();
        this.incluyeCasco = incluyeCasco;
    }
    @Override
    public boolean validarDisponibilidad() { return estado == EstadoEquipo.DISPONIBLE; }
    @Override
    public void registrarArriendo() {
        if (!validarDisponibilidad()) throw new IllegalStateException("Solo se puede arrendar un equipo disponible.");
        estado = EstadoEquipo.ARRENDADO;
    }
    @Override
    public void registrarDevolucion() {
        if (estado != EstadoEquipo.ARRENDADO) throw new IllegalStateException("Solo se puede devolver un equipo que esté arrendado.");
        estado = EstadoEquipo.DEVUELTO;
    }
    public double calcularCostoDiario(int dias) {
        if (dias <= 0) throw new IllegalArgumentException("La cantidad de días debe ser mayor que cero.");
        return calcularCostoDiario() * dias;
    }
    public abstract String getTipo();
    @Override
    public abstract double calcularCostoDiario();
    @Override
    public String obtenerDetalle() { return getTipo() + " " + codigo + " — " + marca + " " + modelo + ", " + cliente.getNombreCompleto() + ", " + estado.getEtiqueta(); }
}



