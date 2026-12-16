/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package cl.hotelmanager.dao;

import cl.hotelmanager.model.TipoHabitacion;
import java.sql.SQLException;
import java.util.List;

public interface TipoHabitacionDAO {

    boolean insertar(TipoHabitacion tipo) throws SQLException;

    List<TipoHabitacion> listarTodos() throws SQLException;

    TipoHabitacion buscarPorId(int id) throws SQLException;

    boolean actualizar(TipoHabitacion tipo) throws SQLException;

    boolean eliminar(int id) throws SQLException;
}
