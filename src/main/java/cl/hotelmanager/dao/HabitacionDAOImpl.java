/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package cl.hotelmanager.dao;

import cl.hotelmanager.database.Conexion;
import cl.hotelmanager.model.Habitacion;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class HabitacionDAOImpl implements HabitacionDAO {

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
    public boolean insertar(Habitacion habitacion)
            throws SQLException {

        String sql = "INSERT INTO HABITACION "
                + "(numero, piso, estado, id_tipo) "
                + "VALUES (?, ?, ?, ?)";

        try (Connection conexion = obtenerConexion();
             PreparedStatement ps = conexion.prepareStatement(sql)) {

            ps.setString(1, habitacion.getNumero());
            ps.setInt(2, habitacion.getPiso());
            ps.setString(3, habitacion.getEstado());
            ps.setInt(4, habitacion.getIdTipo());

            return ps.executeUpdate() > 0;
        }
    }

    @Override
    public List<Habitacion> listarTodos() throws SQLException {

        List<Habitacion> habitaciones = new ArrayList<>();

        String sql = "SELECT * FROM HABITACION "
                + "ORDER BY id_habitacion";

        try (Connection conexion = obtenerConexion();
             PreparedStatement ps = conexion.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                Habitacion habitacion = new Habitacion(
                        rs.getInt("id_habitacion"),
                        rs.getString("numero"),
                        rs.getInt("piso"),
                        rs.getString("estado"),
                        rs.getInt("id_tipo")
                );

                habitaciones.add(habitacion);
            }
        }

        return habitaciones;
    }

    @Override
    public Habitacion buscarPorId(int id) throws SQLException {

        String sql = "SELECT * FROM HABITACION "
                + "WHERE id_habitacion = ?";

        try (Connection conexion = obtenerConexion();
             PreparedStatement ps = conexion.prepareStatement(sql)) {

            ps.setInt(1, id);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {

                    return new Habitacion(
                            rs.getInt("id_habitacion"),
                            rs.getString("numero"),
                            rs.getInt("piso"),
                            rs.getString("estado"),
                            rs.getInt("id_tipo")
                    );
                }
            }
        }

        return null;
    }

    @Override
    public boolean actualizar(Habitacion habitacion)
            throws SQLException {

        String sql = "UPDATE HABITACION SET "
                + "numero = ?, piso = ?, estado = ?, id_tipo = ? "
                + "WHERE id_habitacion = ?";

        try (Connection conexion = obtenerConexion();
             PreparedStatement ps = conexion.prepareStatement(sql)) {

            ps.setString(1, habitacion.getNumero());
            ps.setInt(2, habitacion.getPiso());
            ps.setString(3, habitacion.getEstado());
            ps.setInt(4, habitacion.getIdTipo());
            ps.setInt(5, habitacion.getIdHabitacion());

            return ps.executeUpdate() > 0;
        }
    }

    @Override
    public boolean eliminar(int id) throws SQLException {

        String sql = "DELETE FROM HABITACION "
                + "WHERE id_habitacion = ?";

        try (Connection conexion = obtenerConexion();
             PreparedStatement ps = conexion.prepareStatement(sql)) {

            ps.setInt(1, id);

            return ps.executeUpdate() > 0;
        }
    }
}
