package com.mycompany.sistemaarriendoequiposyeti.repository;

import com.mycompany.sistemaarriendoequiposyeti.dao.EquipoDAO;
import com.mycompany.sistemaarriendoequiposyeti.dao.EquipoDaoMySQL;
import com.mycompany.sistemaarriendoequiposyeti.dao.PersistenciaException;
import com.mycompany.sistemaarriendoequiposyeti.model.Cliente;
import com.mycompany.sistemaarriendoequiposyeti.model.Equipo;
import java.util.List;

public class EquipoRepository {
    private final EquipoDAO dao;
    public EquipoRepository() { this(new EquipoDaoMySQL()); }
    public EquipoRepository(EquipoDAO dao) { this.dao = dao; }
    public List<Equipo> obtenerEquipos() throws PersistenciaException { return dao.obtenerTodos(); }
    public List<Cliente> obtenerClientes() throws PersistenciaException { return dao.obtenerClientes(); }
    public void guardarCliente(Cliente cliente) throws PersistenciaException { dao.guardarCliente(cliente); }
    public void registrar(Equipo equipo) throws PersistenciaException { dao.insertar(equipo); }
    public void actualizar(Equipo equipo) throws PersistenciaException { dao.actualizar(equipo); }
    public void eliminar(int id) throws PersistenciaException { dao.eliminar(id); }
}
