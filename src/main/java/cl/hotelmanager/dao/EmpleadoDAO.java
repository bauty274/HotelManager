/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package cl.hotelmanager.dao;

import cl.hotelmanager.model.Empleado;
import java.sql.SQLException;
import java.util.List;

public interface EmpleadoDAO {

    boolean insertar(Empleado empleado) throws SQLException;

    List<Empleado> listarTodos() throws SQLException;

    Empleado buscarPorId(int id) throws SQLException;

    boolean actualizar(Empleado empleado) throws SQLException;

    boolean eliminar(int id) throws SQLException;
}

