/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package cl.hotelmanager.repository;

import cl.hotelmanager.dao.ReservaDAO;
import cl.hotelmanager.dao.ReservaDAOImpl;
import cl.hotelmanager.model.Reserva;

import java.sql.SQLException;
import java.util.List;

public class ReservaRepository {

    private final ReservaDAO reservaDAO;

    public ReservaRepository() {
        this.reservaDAO = new ReservaDAOImpl();
    }

    public boolean registrar(Reserva reserva) throws SQLException {

        validarReserva(reserva);

        if (requiereDisponibilidad(reserva.getEstado())) {

            boolean disponible = reservaDAO.habitacionDisponible(
                    reserva.getIdHabitacion(),
                    reserva.getFechaEntrada(),
                    reserva.getFechaSalida(),
                    0
            );

            if (!disponible) {
                throw new IllegalArgumentException(
                        "La habitacion no esta disponible "
                        + "para las fechas seleccionadas."
                );
            }
        }

        return reservaDAO.insertar(reserva);
    }

    public List<Reserva> obtenerTodos() throws SQLException {
        return reservaDAO.listarTodos();
    }

    public Reserva obtenerPorId(int id) throws SQLException {

        if (id <= 0) {
            throw new IllegalArgumentException("ID no valido.");
        }

        return reservaDAO.buscarPorId(id);
    }

    public boolean modificar(Reserva reserva) throws SQLException {

        validarReserva(reserva);

        if (reserva.getIdReserva() <= 0) {
            throw new IllegalArgumentException("ID no valido.");
        }

        if (requiereDisponibilidad(reserva.getEstado())) {

            boolean disponible = reservaDAO.habitacionDisponible(
                    reserva.getIdHabitacion(),
                    reserva.getFechaEntrada(),
                    reserva.getFechaSalida(),
                    reserva.getIdReserva()
            );

            if (!disponible) {
                throw new IllegalArgumentException(
                        "La habitacion no esta disponible "
                        + "para las fechas seleccionadas."
                );
            }
        }

        return reservaDAO.actualizar(reserva);
    }

    public boolean eliminar(int id) throws SQLException {

        if (id <= 0) {
            throw new IllegalArgumentException("ID no valido.");
        }

        return reservaDAO.eliminar(id);
    }

    private void validarReserva(Reserva reserva) {

        if (reserva == null || !reserva.validar()) {

            throw new IllegalArgumentException(
                    "Los datos de la reserva no son validos."
            );
        }
    }

    private boolean requiereDisponibilidad(String estado) {

        return "Pendiente".equalsIgnoreCase(estado)
                || "Confirmada".equalsIgnoreCase(estado);
    }
}

