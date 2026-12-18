package com.mycompany.sistemaarriendoequiposyeti.dao;

import com.mycompany.sistemaarriendoequiposyeti.conexion.ConexionBD;
import com.mycompany.sistemaarriendoequiposyeti.model.Cliente;
import com.mycompany.sistemaarriendoequiposyeti.model.Equipo;
import com.mycompany.sistemaarriendoequiposyeti.model.Esqui;
import com.mycompany.sistemaarriendoequiposyeti.model.EstadoEquipo;
import com.mycompany.sistemaarriendoequiposyeti.model.Snowboard;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class EquipoDaoMySQL implements EquipoDAO {
    @Override
    public List<Equipo> obtenerTodos() throws PersistenciaException {
        String sql = "SELECT * FROM equipos e "
        + "JOIN clientes c ON c.id = e.cliente_id "
        + "ORDER BY e.id";

        List<Equipo> equipos = new ArrayList<>();

        try (Connection conexion = ConexionBD.getConnection();
             PreparedStatement sentencia = conexion.prepareStatement(sql);
             ResultSet resultado = sentencia.executeQuery()) {

            while (resultado.next()) {
                Cliente cliente = new Cliente(
                        resultado.getInt("cliente_id"),
                        resultado.getInt("rut"),
                        resultado.getString("nombre_completo"),
                        resultado.getString("telefono")
                );

                EstadoEquipo estado =
                        EstadoEquipo.desdeEtiqueta(resultado.getString("estado"));

                String tipo = resultado.getString("tipo");
                Equipo equipo;

                if (Esqui.TIPO.equalsIgnoreCase(tipo)) {
                    equipo = new Esqui(
                            resultado.getString("codigo"),
                            resultado.getString("marca"),
                            resultado.getString("modelo"),
                            resultado.getBoolean("incluye_casco"),
                            resultado.getString("tipo_detalle"),
                            resultado.getBoolean("incluye_complemento"),
                            estado,
                            cliente
                    );
                } else if (Snowboard.TIPO.equalsIgnoreCase(tipo)) {
                    equipo = new Snowboard(
                            resultado.getString("codigo"),
                            resultado.getString("marca"),
                            resultado.getString("modelo"),
                            resultado.getBoolean("incluye_casco"),
                            resultado.getString("tipo_detalle"),
                            resultado.getBoolean("incluye_complemento"),
                            estado,
                            cliente
                    );
                } else {
                    throw new IllegalArgumentException(
                            "Tipo de equipo desconocido en la base: " + tipo
                    );
                }

                equipo.setId(resultado.getInt("id"));
                equipos.add(equipo);
            }

            return equipos;

        } catch (SQLException | IllegalArgumentException e) {
            throw new PersistenciaException(
                    "Error al cargar equipos: " + e.getMessage(), e);
        }
    }

    @Override
    public List<Cliente> obtenerClientes() throws PersistenciaException {
        List<Cliente> clientes = new ArrayList<>();
        try (Connection conexion = ConexionBD.getConnection(); PreparedStatement sentencia = conexion.prepareStatement("SELECT id, rut, nombre_completo, telefono FROM clientes ORDER BY nombre_completo"); ResultSet resultado = sentencia.executeQuery()) {
            while (resultado.next()) clientes.add(new Cliente(resultado.getInt("id"), resultado.getInt("rut"), resultado.getString("nombre_completo"), resultado.getString("telefono")));
            return clientes;
        } catch (SQLException | IllegalArgumentException e) {
            throw new PersistenciaException("No se pudieron cargar los clientes. Revisa la conexión y la estructura de MySQL.", e);
        }
    }

    @Override
    public void guardarCliente(Cliente cliente) throws PersistenciaException {
        String sql = "INSERT INTO clientes (rut, nombre_completo, telefono) VALUES (?, ?, ?) ON DUPLICATE KEY UPDATE nombre_completo=VALUES(nombre_completo), telefono=VALUES(telefono)";
        try (Connection conexion = ConexionBD.getConnection(); PreparedStatement sentencia = conexion.prepareStatement(sql)) {
            sentencia.setInt(1, cliente.getRut());
            sentencia.setString(2, cliente.getNombreCompleto());
            sentencia.setString(3, cliente.getTelefono());
            sentencia.executeUpdate();
        } catch (SQLException e) {
            throw new PersistenciaException("No se pudo guardar el cliente: " + e.getMessage(), e);
        }
    }

    @Override
    public void insertar(Equipo equipo) throws PersistenciaException {
        String sqlCuenta =
                "SELECT COUNT(*) FROM equipos WHERE cliente_id=? AND tipo=?";

        String sqlInsert =
                "INSERT INTO equipos "
                + "(codigo, tipo, marca, modelo, incluye_casco, estado, "
                + "cliente_id, tipo_detalle, incluye_complemento) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";

        Connection conexion = null;

        try {
            conexion = ConexionBD.getConnection();
            conexion.setAutoCommit(false);

            int clienteId = buscarClienteId(
                    conexion,
                    equipo.getCliente().getRut()
            );

            bloquearCliente(conexion, clienteId);

            try (PreparedStatement cuenta =
                         conexion.prepareStatement(sqlCuenta)) {
                cuenta.setInt(1, clienteId);
                cuenta.setString(2, equipo.getTipo());

                try (ResultSet resultado = cuenta.executeQuery()) {
                    resultado.next();

                    if (resultado.getInt(1) >= 3) {
                        String tipo = Esqui.TIPO.equalsIgnoreCase(equipo.getTipo())
                                ? "esquís"
                                : "tablas de snowboard";

                        throw new PersistenciaException(
                                "El cliente ya alcanzó el máximo de 3 "
                                + tipo + "."
                        );
                    }
                }
            }

            try (PreparedStatement insertar = conexion.prepareStatement(
                    sqlInsert,
                    Statement.RETURN_GENERATED_KEYS
            )) {
                insertar.setString(1, equipo.getCodigo());
                insertar.setString(2, equipo.getTipo());
                insertar.setString(3, equipo.getMarca());
                insertar.setString(4, equipo.getModelo());
                insertar.setBoolean(5, equipo.isIncluyeCasco());
                insertar.setString(6, equipo.getEstado().getEtiqueta());
                insertar.setInt(7, clienteId);
                insertar.setString(8, detalleTipo(equipo));
                insertar.setBoolean(9, complemento(equipo));

                insertar.executeUpdate();

                try (ResultSet claves = insertar.getGeneratedKeys()) {
                    if (claves.next()) {
                        equipo.setId(claves.getInt(1));
                    }
                }
            }

            conexion.commit();

        } catch (PersistenciaException e) {
            revertir(conexion);
            throw e;
        } catch (SQLException e) {
            revertir(conexion);
            throw new PersistenciaException(
                    "No se pudo registrar el equipo: " + e.getMessage(), e
            );
        } finally {
            if (conexion != null) {
                try {
                    conexion.close();
                } catch (SQLException e) {
                }
            }
        }
    }
    @Override
    public void actualizar(Equipo equipo) throws PersistenciaException {
        String sqlCuenta = "SELECT id FROM equipos WHERE cliente_id=? AND tipo=? AND id<>?";
        String sqlActualizar = "UPDATE equipos SET marca=?, modelo=?, incluye_casco=?, estado=?, cliente_id=?, tipo_detalle=?, incluye_complemento=? WHERE id=?";
        Connection conexion = null;
        try {
            conexion = ConexionBD.getConnection();
            conexion.setAutoCommit(false);
            int clienteId = buscarClienteId(conexion, equipo.getCliente().getRut());
            bloquearCliente(conexion, clienteId);
            try (PreparedStatement cuenta = conexion.prepareStatement(sqlCuenta)) {
                cuenta.setInt(1, clienteId);
                cuenta.setString(2, equipo.getTipo());
                cuenta.setInt(3, equipo.getId());
                try (ResultSet resultado = cuenta.executeQuery()) {
                    int total = 0;
                    while (resultado.next()) total++;
                    if (total >= 3) throw new PersistenciaException("El cliente ya alcanz\u00F3 el m\u00E1ximo de 3 " + ("Esqu\u00ED".equals(equipo.getTipo()) ? "esqu\u00EDs" : "tablas de snowboard") + ".");
                }
            }
            try (PreparedStatement sentencia = conexion.prepareStatement(sqlActualizar)) {
                sentencia.setString(1, equipo.getMarca());
                sentencia.setString(2, equipo.getModelo());
                sentencia.setBoolean(3, equipo.isIncluyeCasco());
                sentencia.setString(4, equipo.getEstado().getEtiqueta());
                sentencia.setInt(5, clienteId);
                sentencia.setString(6, detalleTipo(equipo));
                sentencia.setBoolean(7, complemento(equipo));
                sentencia.setInt(8, equipo.getId());
                if (sentencia.executeUpdate() == 0) throw new PersistenciaException("El equipo ya no existe en la base de datos.");
            }
            conexion.commit();
        } catch (PersistenciaException e) {
            revertir(conexion);
            throw e;
        } catch (SQLException e) {
            revertir(conexion);
            throw new PersistenciaException("No se pudo actualizar el equipo: " + e.getMessage(), e);
        } finally {
            if (conexion != null) try { conexion.close(); } catch (SQLException e) { }
        }
    }
    @Override
    public void eliminar(int id) throws PersistenciaException {
        try (Connection conexion = ConexionBD.getConnection(); PreparedStatement sentencia = conexion.prepareStatement("DELETE FROM equipos WHERE id=?")) {
            sentencia.setInt(1, id);
            if (sentencia.executeUpdate() == 0) throw new PersistenciaException("El equipo seleccionado ya no existe.");
        } catch (SQLException e) {
            throw new PersistenciaException("No se pudo eliminar el equipo: " + e.getMessage(), e);
        }
    }

    private int buscarClienteId(Connection conexion, int rut)
            throws SQLException {
        try (PreparedStatement sentencia =
                conexion.prepareStatement(
                        "SELECT id FROM clientes WHERE rut=?")) {
            sentencia.setInt(1, rut);

            try (ResultSet resultado = sentencia.executeQuery()) {
                if (resultado.next()) {
                    return resultado.getInt(1);
                }
            }
        }

        throw new SQLException("El cliente seleccionado no existe.");
    }

    private String detalleTipo(Equipo equipo) { return equipo instanceof Esqui ? ((Esqui) equipo).getTipoEsqui() : ((Snowboard) equipo).getTipoSnowboard(); }
    private boolean complemento(Equipo equipo) { return equipo instanceof Esqui ? ((Esqui) equipo).isIncluyeGuantes() : ((Snowboard) equipo).isIncluyeMunequeras(); }
    private void revertir(Connection conexion) { if (conexion != null) try { conexion.rollback(); } catch (SQLException ignored) { } }
    
    private void bloquearCliente(Connection conexion, int clienteId)
            throws SQLException {
        String sql = "SELECT id FROM clientes WHERE id=? FOR UPDATE";

        try (PreparedStatement sentencia = conexion.prepareStatement(sql)) {
            sentencia.setInt(1, clienteId);

            try (ResultSet resultado = sentencia.executeQuery()) {
                if (!resultado.next()) {
                    throw new SQLException("El cliente seleccionado no existe.");
                }
            }
        }
    }
}






