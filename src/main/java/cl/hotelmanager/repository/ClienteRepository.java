/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package cl.hotelmanager.repository;

import cl.hotelmanager.dao.ClienteDAO;
import cl.hotelmanager.dao.ClienteDAOImpl;
import cl.hotelmanager.model.Cliente;

import java.sql.SQLException;
import java.util.List;

public class ClienteRepository {

    private final ClienteDAO clienteDAO;

    public ClienteRepository() {
        this.clienteDAO = new ClienteDAOImpl();
    }

    public boolean registrar(Cliente cliente) throws SQLException {

        if (cliente == null || !cliente.validar()) {
            throw new IllegalArgumentException(
                    "Los datos del cliente no son validos."
            );
        }

        return clienteDAO.insertar(cliente);
    }

    public List<Cliente> obtenerTodos() throws SQLException {
        return clienteDAO.listarTodos();
    }

    public Cliente obtenerPorId(int id) throws SQLException {

        if (id <= 0) {
            throw new IllegalArgumentException("ID no valido.");
        }

        return clienteDAO.buscarPorId(id);
    }

    public boolean modificar(Cliente cliente) throws SQLException {

        if (cliente == null || cliente.getId() <= 0
                || !cliente.validar()) {
            throw new IllegalArgumentException(
                    "Los datos del cliente no son validos."
            );
        }

        return clienteDAO.actualizar(cliente);
    }

    public boolean eliminar(int id) throws SQLException {

        if (id <= 0) {
            throw new IllegalArgumentException("ID no valido.");
        }

        return clienteDAO.eliminar(id);
    }
}
