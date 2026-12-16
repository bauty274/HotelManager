/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package cl.hotelmanager.repository;

import cl.hotelmanager.dao.HabitacionDAO;
import cl.hotelmanager.dao.HabitacionDAOImpl;
import cl.hotelmanager.model.Habitacion;

import java.sql.SQLException;
import java.util.List;

public class HabitacionRepository {

    private final HabitacionDAO habitacionDAO;

    public HabitacionRepository() {
        this.habitacionDAO = new HabitacionDAOImpl();
    }

    public boolean registrar(Habitacion habitacion)
            throws SQLException {

        validarHabitacion(habitacion);

        return habitacionDAO.insertar(habitacion);
    }

    public List<Habitacion> obtenerTodos()
            throws SQLException {

        return habitacionDAO.listarTodos();
    }

    public Habitacion obtenerPorId(int id)
            throws SQLException {

        if (id <= 0) {
            throw new IllegalArgumentException("ID no valido.");
        }

        return habitacionDAO.buscarPorId(id);
    }

    public boolean modificar(Habitacion habitacion)
            throws SQLException {

        validarHabitacion(habitacion);

        if (habitacion.getIdHabitacion() <= 0) {
            throw new IllegalArgumentException("ID no valido.");
        }

        return habitacionDAO.actualizar(habitacion);
    }

    public boolean eliminar(int id)
            throws SQLException {

        if (id <= 0) {
            throw new IllegalArgumentException("ID no valido.");
        }

        return habitacionDAO.eliminar(id);
    }

    private void validarHabitacion(Habitacion habitacion) {

        if (habitacion == null || !habitacion.validar()) {

            throw new IllegalArgumentException(
                    "Los datos de la habitacion no son validos."
            );
        }
    }
}

