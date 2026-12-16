/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package cl.hotelmanager.dao;

import cl.hotelmanager.model.Habitacion;
import java.sql.SQLException;
import java.util.List;

public interface HabitacionDAO {

    boolean insertar(Habitacion habitacion) throws SQLException;

    List<Habitacion> listarTodos() throws SQLException;

    Habitacion buscarPorId(int id) throws SQLException;

    boolean actualizar(Habitacion habitacion) throws SQLException;

    boolean eliminar(int id) throws SQLException;
}

