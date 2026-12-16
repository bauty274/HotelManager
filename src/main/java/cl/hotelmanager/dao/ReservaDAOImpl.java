/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package cl.hotelmanager.dao;

import cl.hotelmanager.database.Conexion;
import cl.hotelmanager.model.Reserva;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ReservaDAOImpl implements ReservaDAO {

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
    public boolean insertar(Reserva reserva) throws SQLException {

        String sql = "INSERT INTO RESERVA "
                + "(fecha_reserva, fecha_entrada, fecha_salida, "
                + "estado, precio_noche, id_cliente, "
                + "id_habitacion, id_empleado) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection conexion = obtenerConexion();
             PreparedStatement ps = conexion.prepareStatement(sql)) {

            ps.setDate(1, Date.valueOf(reserva.getFechaReserva()));
            ps.setDate(2, Date.valueOf(reserva.getFechaEntrada()));
            ps.setDate(3, Date.valueOf(reserva.getFechaSalida()));
            ps.setString(4, reserva.getEstado());
            ps.setDouble(5, reserva.getPrecioNoche());
            ps.setInt(6, reserva.getIdCliente());
            ps.setInt(7, reserva.getIdHabitacion());
            ps.setInt(8, reserva.getIdEmpleado());

            return ps.executeUpdate() > 0;
        }
    }

    @Override
    public List<Reserva> listarTodos() throws SQLException {

        List<Reserva> reservas = new ArrayList<>();

        String sql = "SELECT * FROM RESERVA ORDER BY id_reserva";

        try (Connection conexion = obtenerConexion();
             PreparedStatement ps = conexion.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                Reserva reserva = new Reserva(
                        rs.getInt("id_reserva"),
                        rs.getDate("fecha_reserva").toLocalDate(),
                        rs.getDate("fecha_entrada").toLocalDate(),
                        rs.getDate("fecha_salida").toLocalDate(),
                        rs.getString("estado"),
                        rs.getDouble("precio_noche"),
                        rs.getInt("id_cliente"),
                        rs.getInt("id_habitacion"),
                        rs.getInt("id_empleado")
                );

                reservas.add(reserva);
            }
        }

        return reservas;
    }

    @Override
    public Reserva buscarPorId(int id) throws SQLException {

        String sql = "SELECT * FROM RESERVA WHERE id_reserva = ?";

        try (Connection conexion = obtenerConexion();
             PreparedStatement ps = conexion.prepareStatement(sql)) {

            ps.setInt(1, id);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {

                    return new Reserva(
                            rs.getInt("id_reserva"),
                            rs.getDate("fecha_reserva").toLocalDate(),
                            rs.getDate("fecha_entrada").toLocalDate(),
                            rs.getDate("fecha_salida").toLocalDate(),
                            rs.getString("estado"),
                            rs.getDouble("precio_noche"),
                            rs.getInt("id_cliente"),
                            rs.getInt("id_habitacion"),
                            rs.getInt("id_empleado")
                    );
                }
            }
        }

        return null;
    }

    @Override
    public boolean actualizar(Reserva reserva) throws SQLException {

        String sql = "UPDATE RESERVA SET "
                + "fecha_reserva = ?, fecha_entrada = ?, "
                + "fecha_salida = ?, estado = ?, precio_noche = ?, "
                + "id_cliente = ?, id_habitacion = ?, id_empleado = ? "
                + "WHERE id_reserva = ?";

        try (Connection conexion = obtenerConexion();
             PreparedStatement ps = conexion.prepareStatement(sql)) {

            ps.setDate(1, Date.valueOf(reserva.getFechaReserva()));
            ps.setDate(2, Date.valueOf(reserva.getFechaEntrada()));
            ps.setDate(3, Date.valueOf(reserva.getFechaSalida()));
            ps.setString(4, reserva.getEstado());
            ps.setDouble(5, reserva.getPrecioNoche());
            ps.setInt(6, reserva.getIdCliente());
            ps.setInt(7, reserva.getIdHabitacion());
            ps.setInt(8, reserva.getIdEmpleado());
            ps.setInt(9, reserva.getIdReserva());

            return ps.executeUpdate() > 0;
        }
    }

    @Override
    public boolean eliminar(int id) throws SQLException {

        String sql = "DELETE FROM RESERVA WHERE id_reserva = ?";

        try (Connection conexion = obtenerConexion();
             PreparedStatement ps = conexion.prepareStatement(sql)) {

            ps.setInt(1, id);

            return ps.executeUpdate() > 0;
        }
    }

    @Override
    public boolean habitacionDisponible(
            int idHabitacion,
            java.time.LocalDate fechaEntrada,
            java.time.LocalDate fechaSalida,
            int idReservaExcluir
    ) throws SQLException {

        String sql = "SELECT COUNT(*) "
                + "FROM HABITACION h "
                + "WHERE h.id_habitacion = ? "
                + "AND h.estado = 'Disponible' "
                + "AND NOT EXISTS ("
                + "SELECT 1 FROM RESERVA r "
                + "WHERE r.id_habitacion = h.id_habitacion "
                + "AND r.estado IN ('Pendiente', 'Confirmada') "
                + "AND r.fecha_entrada < ? "
                + "AND r.fecha_salida > ? "
                + "AND r.id_reserva <> ?"
                + ")";

        try (Connection conexion = obtenerConexion();
             PreparedStatement ps = conexion.prepareStatement(sql)) {

            ps.setInt(1, idHabitacion);
            ps.setDate(2, Date.valueOf(fechaSalida));
            ps.setDate(3, Date.valueOf(fechaEntrada));
            ps.setInt(4, idReservaExcluir);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {
                    return rs.getInt(1) > 0;
                }
            }
        }

        return false;
    }
}

