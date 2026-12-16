/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package cl.hotelmanager.repository;

import cl.hotelmanager.dao.TipoHabitacionDAO;
import cl.hotelmanager.dao.TipoHabitacionDAOImpl;
import cl.hotelmanager.model.TipoHabitacion;

import java.sql.SQLException;
import java.util.List;

public class TipoHabitacionRepository {

    private final TipoHabitacionDAO tipoDAO;

    public TipoHabitacionRepository() {
        this.tipoDAO = new TipoHabitacionDAOImpl();
    }

    public boolean registrar(TipoHabitacion tipo) throws SQLException {

        validarTipo(tipo);

        return tipoDAO.insertar(tipo);
    }

    public List<TipoHabitacion> obtenerTodos() throws SQLException {
        return tipoDAO.listarTodos();
    }

    public TipoHabitacion obtenerPorId(int id) throws SQLException {

        if (id <= 0) {
            throw new IllegalArgumentException("ID no valido.");
        }

        return tipoDAO.buscarPorId(id);
    }

    public boolean modificar(TipoHabitacion tipo) throws SQLException {

        validarTipo(tipo);

        if (tipo.getIdTipo() <= 0) {
            throw new IllegalArgumentException("ID no valido.");
        }

        return tipoDAO.actualizar(tipo);
    }

    public boolean eliminar(int id) throws SQLException {

        if (id <= 0) {
            throw new IllegalArgumentException("ID no valido.");
        }

        return tipoDAO.eliminar(id);
    }

    private void validarTipo(TipoHabitacion tipo) {

        if (tipo == null
                || tipo.getNombreTipo() == null
                || tipo.getNombreTipo().trim().isEmpty()
                || tipo.getCapacidad() <= 0
                || tipo.getPrecioBase() < 0) {

            throw new IllegalArgumentException(
                    "Los datos del tipo de habitacion no son validos."
            );
        }
    }
}

