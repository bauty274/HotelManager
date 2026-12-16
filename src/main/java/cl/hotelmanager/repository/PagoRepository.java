/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package cl.hotelmanager.repository;

import cl.hotelmanager.dao.PagoDAO;
import cl.hotelmanager.dao.PagoDAOImpl;
import cl.hotelmanager.model.Pago;

import java.sql.SQLException;
import java.util.List;

public class PagoRepository {

    private final PagoDAO pagoDAO;

    public PagoRepository() {
        this.pagoDAO = new PagoDAOImpl();
    }

    public boolean registrar(Pago pago) throws SQLException {

        validarPago(pago);

        return pagoDAO.insertar(pago);
    }

    public List<Pago> obtenerTodos() throws SQLException {
        return pagoDAO.listarTodos();
    }

    public Pago obtenerPorId(int id) throws SQLException {

        if (id <= 0) {
            throw new IllegalArgumentException("ID no valido.");
        }

        return pagoDAO.buscarPorId(id);
    }

    public boolean modificar(Pago pago) throws SQLException {

        validarPago(pago);

        if (pago.getIdPago() <= 0) {
            throw new IllegalArgumentException("ID no valido.");
        }

        return pagoDAO.actualizar(pago);
    }

    public boolean eliminar(int id) throws SQLException {

        if (id <= 0) {
            throw new IllegalArgumentException("ID no valido.");
        }

        return pagoDAO.eliminar(id);
    }

    private void validarPago(Pago pago) {

        if (pago == null || !pago.validar()) {

            throw new IllegalArgumentException(
                    "Los datos del pago no son validos."
            );
        }
    }
}

