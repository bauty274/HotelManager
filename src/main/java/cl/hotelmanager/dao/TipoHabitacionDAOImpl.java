/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package cl.hotelmanager.dao;

import cl.hotelmanager.database.Conexion;
import cl.hotelmanager.model.TipoHabitacion;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class TipoHabitacionDAOImpl implements TipoHabitacionDAO {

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
    public boolean insertar(TipoHabitacion tipo) throws SQLException {

        String sql = "INSERT INTO TIPO_HABITACION "
                + "(nombre_tipo, descripcion, capacidad, precio_base) "
                + "VALUES (?, ?, ?, ?)";

        try (Connection conexion = obtenerConexion();
             PreparedStatement ps = conexion.prepareStatement(sql)) {

            ps.setString(1, tipo.getNombreTipo());
            ps.setString(2, tipo.getDescripcion());
            ps.setInt(3, tipo.getCapacidad());
            ps.setDouble(4, tipo.getPrecioBase());

            return ps.executeUpdate() > 0;
        }
    }

    @Override
    public List<TipoHabitacion> listarTodos() throws SQLException {

        List<TipoHabitacion> tipos = new ArrayList<>();

        String sql = "SELECT * FROM TIPO_HABITACION ORDER BY id_tipo";

        try (Connection conexion = obtenerConexion();
             PreparedStatement ps = conexion.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                TipoHabitacion tipo = new TipoHabitacion(
                        rs.getInt("id_tipo"),
                        rs.getString("nombre_tipo"),
                        rs.getString("descripcion"),
                        rs.getInt("capacidad"),
                        rs.getDouble("precio_base")
                );

                tipos.add(tipo);
            }
        }

        return tipos;
    }

    @Override
    public TipoHabitacion buscarPorId(int id) throws SQLException {

        String sql = "SELECT * FROM TIPO_HABITACION WHERE id_tipo = ?";

        try (Connection conexion = obtenerConexion();
             PreparedStatement ps = conexion.prepareStatement(sql)) {

            ps.setInt(1, id);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {
                    return new TipoHabitacion(
                            rs.getInt("id_tipo"),
                            rs.getString("nombre_tipo"),
                            rs.getString("descripcion"),
                            rs.getInt("capacidad"),
                            rs.getDouble("precio_base")
                    );
                }
            }
        }

        return null;
    }

    @Override
    public boolean actualizar(TipoHabitacion tipo) throws SQLException {

        String sql = "UPDATE TIPO_HABITACION SET "
                + "nombre_tipo = ?, descripcion = ?, "
                + "capacidad = ?, precio_base = ? "
                + "WHERE id_tipo = ?";

        try (Connection conexion = obtenerConexion();
             PreparedStatement ps = conexion.prepareStatement(sql)) {

            ps.setString(1, tipo.getNombreTipo());
            ps.setString(2, tipo.getDescripcion());
            ps.setInt(3, tipo.getCapacidad());
            ps.setDouble(4, tipo.getPrecioBase());
            ps.setInt(5, tipo.getIdTipo());

            return ps.executeUpdate() > 0;
        }
    }

    @Override
    public boolean eliminar(int id) throws SQLException {

        String sql = "DELETE FROM TIPO_HABITACION WHERE id_tipo = ?";

        try (Connection conexion = obtenerConexion();
             PreparedStatement ps = conexion.prepareStatement(sql)) {

            ps.setInt(1, id);

            return ps.executeUpdate() > 0;
        }
    }
}

