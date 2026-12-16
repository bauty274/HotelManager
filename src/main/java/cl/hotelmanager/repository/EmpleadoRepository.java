/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package cl.hotelmanager.repository;

import cl.hotelmanager.dao.EmpleadoDAO;
import cl.hotelmanager.dao.EmpleadoDAOImpl;
import cl.hotelmanager.model.Empleado;

import java.sql.SQLException;
import java.util.List;

public class EmpleadoRepository {

    private final EmpleadoDAO empleadoDAO;

    public EmpleadoRepository() {
        this.empleadoDAO = new EmpleadoDAOImpl();
    }

    public boolean registrar(Empleado empleado) throws SQLException {

        validarEmpleado(empleado);

        return empleadoDAO.insertar(empleado);
    }

    public List<Empleado> obtenerTodos() throws SQLException {

        return empleadoDAO.listarTodos();
    }

    public Empleado obtenerPorId(int id) throws SQLException {

        if (id <= 0) {
            throw new IllegalArgumentException("ID no valido.");
        }

        return empleadoDAO.buscarPorId(id);
    }

    public boolean modificar(Empleado empleado) throws SQLException {

        validarEmpleado(empleado);

        if (empleado.getId() <= 0) {
            throw new IllegalArgumentException("ID no valido.");
        }

        return empleadoDAO.actualizar(empleado);
    }

    public boolean eliminar(int id) throws SQLException {

        if (id <= 0) {
            throw new IllegalArgumentException("ID no valido.");
        }

        return empleadoDAO.eliminar(id);
    }

    private void validarEmpleado(Empleado empleado) {

        if (empleado == null || !empleado.validar()) {

            throw new IllegalArgumentException(
                    "Los datos del empleado no son validos."
            );
        }
    }
}

