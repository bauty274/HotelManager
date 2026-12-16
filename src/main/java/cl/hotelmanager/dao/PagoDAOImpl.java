/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package cl.hotelmanager.dao;

import cl.hotelmanager.database.Conexion;
import cl.hotelmanager.model.Pago;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class PagoDAOImpl implements PagoDAO {

    private Connection obtenerConexion() throws SQLException {

        Connection conexion = Conexion.obtenerConexion();

        if (conexion == null) {
            throw new SQLException(
                    "No fue posible conectar con MariaDB."
            );
        }

        return conexion;
    }

    @Override
    public boolean insertar(Pago pago) throws SQLException {

        String sql = "INSERT INTO PAGO "
                + "(fecha_pago, monto, metodo_pago, estado, id_reserva) "
                + "VALUES (?, ?, ?, ?, ?)";

        try (Connection conexion = obtenerConexion();
             PreparedStatement ps = conexion.prepareStatement(sql)) {

            ps.setDate(1, Date.valueOf(pago.getFechaPago()));
            ps.setDouble(2, pago.getMonto());
            ps.setString(3, pago.getMetodoPago());
            ps.setString(4, pago.getEstado());
            ps.setInt(5, pago.getIdReserva());

            return ps.executeUpdate() > 0;
        }
    }

    @Override
    public List<Pago> listarTodos() throws SQLException {

        List<Pago> pagos = new ArrayList<>();

        String sql = "SELECT * FROM PAGO ORDER BY id_pago";

        try (Connection conexion = obtenerConexion();
             PreparedStatement ps = conexion.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                Pago pago = new Pago(
                        rs.getInt("id_pago"),
                        rs.getDate("fecha_pago").toLocalDate(),
                        rs.getDouble("monto"),
                        rs.getString("metodo_pago"),
                        rs.getString("estado"),
                        rs.getInt("id_reserva")
                );

                pagos.add(pago);
            }
        }

        return pagos;
    }

    @Override
    public Pago buscarPorId(int id) throws SQLException {

        String sql = "SELECT * FROM PAGO WHERE id_pago = ?";

        try (Connection conexion = obtenerConexion();
             PreparedStatement ps = conexion.prepareStatement(sql)) {

            ps.setInt(1, id);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {

                    return new Pago(
                            rs.getInt("id_pago"),
                            rs.getDate("fecha_pago").toLocalDate(),
                            rs.getDouble("monto"),
                            rs.getString("metodo_pago"),
                            rs.getString("estado"),
                            rs.getInt("id_reserva")
                    );
                }
            }
        }

        return null;
    }

    @Override
    public boolean actualizar(Pago pago) throws SQLException {

        String sql = "UPDATE PAGO SET "
                + "fecha_pago = ?, monto = ?, metodo_pago = ?, "
                + "estado = ?, id_reserva = ? "
                + "WHERE id_pago = ?";

        try (Connection conexion = obtenerConexion();
             PreparedStatement ps = conexion.prepareStatement(sql)) {

            ps.setDate(1, Date.valueOf(pago.getFechaPago()));
            ps.setDouble(2, pago.getMonto());
            ps.setString(3, pago.getMetodoPago());
            ps.setString(4, pago.getEstado());
            ps.setInt(5, pago.getIdReserva());
            ps.setInt(6, pago.getIdPago());

            return ps.executeUpdate() > 0;
        }
    }

    @Override
    public boolean eliminar(int id) throws SQLException {

        String sql = "DELETE FROM PAGO WHERE id_pago = ?";

        try (Connection conexion = obtenerConexion();
             PreparedStatement ps = conexion.prepareStatement(sql)) {

            ps.setInt(1, id);

            return ps.executeUpdate() > 0;
        }
    }
}

