/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package cl.hotelmanager.dao;

import cl.hotelmanager.model.Pago;
import java.sql.SQLException;
import java.util.List;

public interface PagoDAO {

    boolean insertar(Pago pago) throws SQLException;

    List<Pago> listarTodos() throws SQLException;

    Pago buscarPorId(int id) throws SQLException;

    boolean actualizar(Pago pago) throws SQLException;

    boolean eliminar(int id) throws SQLException;
}

