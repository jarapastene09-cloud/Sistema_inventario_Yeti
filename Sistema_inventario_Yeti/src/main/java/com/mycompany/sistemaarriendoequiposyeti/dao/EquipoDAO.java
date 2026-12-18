package com.mycompany.sistemaarriendoequiposyeti.dao;

import com.mycompany.sistemaarriendoequiposyeti.model.Cliente;
import com.mycompany.sistemaarriendoequiposyeti.model.Equipo;
import java.util.List;

public interface EquipoDAO {
    List<Equipo> obtenerTodos() throws PersistenciaException;
    List<Cliente> obtenerClientes() throws PersistenciaException;
    void guardarCliente(Cliente cliente) throws PersistenciaException;
    void insertar(Equipo equipo) throws PersistenciaException;
    void actualizar(Equipo equipo) throws PersistenciaException;
    void eliminar(int id) throws PersistenciaException;
}
