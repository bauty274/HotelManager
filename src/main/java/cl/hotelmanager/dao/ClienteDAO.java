/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package cl.hotelmanager.dao;

import cl.hotelmanager.model.Cliente;
import java.sql.SQLException;
import java.util.List;

public interface ClienteDAO {

    boolean insertar(Cliente cliente) throws SQLException;

    List<Cliente> listarTodos() throws SQLException;

    Cliente buscarPorId(int id) throws SQLException;

    boolean actualizar(Cliente cliente) throws SQLException;

    boolean eliminar(int id) throws SQLException;
}

