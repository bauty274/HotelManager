/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package cl.hotelmanager.dao;

import cl.hotelmanager.model.Reserva;
import java.sql.SQLException;
import java.util.List;

public interface ReservaDAO {

    boolean insertar(Reserva reserva) throws SQLException;

    List<Reserva> listarTodos() throws SQLException;

    Reserva buscarPorId(int id) throws SQLException;

    boolean actualizar(Reserva reserva) throws SQLException;

    boolean eliminar(int id) throws SQLException;

    boolean habitacionDisponible(
            int idHabitacion,
            java.time.LocalDate fechaEntrada,
            java.time.LocalDate fechaSalida,
            int idReservaExcluir
    ) throws SQLException;
}

