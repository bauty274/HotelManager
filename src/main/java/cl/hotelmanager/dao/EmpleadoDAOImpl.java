/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package cl.hotelmanager.dao;

import cl.hotelmanager.database.Conexion;
import cl.hotelmanager.model.Empleado;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class EmpleadoDAOImpl implements EmpleadoDAO {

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
    public boolean insertar(Empleado empleado) throws SQLException {

        String sql = "INSERT INTO EMPLEADO "
                + "(rut, nombre, apellido, correo, cargo) "
                + "VALUES (?, ?, ?, ?, ?)";

        try (Connection conexion = obtenerConexion();
             PreparedStatement ps = conexion.prepareStatement(sql)) {

            ps.setString(1, empleado.getRut());
            ps.setString(2, empleado.getNombre());
            ps.setString(3, empleado.getApellido());
            ps.setString(4, empleado.getCorreo());
            ps.setString(5, empleado.getCargo());

            return ps.executeUpdate() > 0;
        }
    }

    @Override
    public List<Empleado> listarTodos() throws SQLException {

        List<Empleado> empleados = new ArrayList<>();

        String sql = "SELECT * FROM EMPLEADO ORDER BY id_empleado";

        try (Connection conexion = obtenerConexion();
             PreparedStatement ps = conexion.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                Empleado empleado = new Empleado(
                        rs.getInt("id_empleado"),
                        rs.getString("rut"),
                        rs.getString("nombre"),
                        rs.getString("apellido"),
                        rs.getString("correo"),
                        rs.getString("cargo")
                );

                empleados.add(empleado);
            }
        }

        return empleados;
    }

    @Override
    public Empleado buscarPorId(int id) throws SQLException {

        String sql = "SELECT * FROM EMPLEADO "
                + "WHERE id_empleado = ?";

        try (Connection conexion = obtenerConexion();
             PreparedStatement ps = conexion.prepareStatement(sql)) {

            ps.setInt(1, id);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {

                    return new Empleado(
                            rs.getInt("id_empleado"),
                            rs.getString("rut"),
                            rs.getString("nombre"),
                            rs.getString("apellido"),
                            rs.getString("correo"),
                            rs.getString("cargo")
                    );
                }
            }
        }

        return null;
    }

    @Override
    public boolean actualizar(Empleado empleado) throws SQLException {

        String sql = "UPDATE EMPLEADO SET "
                + "rut = ?, nombre = ?, apellido = ?, "
                + "correo = ?, cargo = ? "
                + "WHERE id_empleado = ?";

        try (Connection conexion = obtenerConexion();
             PreparedStatement ps = conexion.prepareStatement(sql)) {

            ps.setString(1, empleado.getRut());
            ps.setString(2, empleado.getNombre());
            ps.setString(3, empleado.getApellido());
            ps.setString(4, empleado.getCorreo());
            ps.setString(5, empleado.getCargo());
            ps.setInt(6, empleado.getId());

            return ps.executeUpdate() > 0;
        }
    }

    @Override
    public boolean eliminar(int id) throws SQLException {

        String sql = "DELETE FROM EMPLEADO "
                + "WHERE id_empleado = ?";

        try (Connection conexion = obtenerConexion();
             PreparedStatement ps = conexion.prepareStatement(sql)) {

            ps.setInt(1, id);

            return ps.executeUpdate() > 0;
        }
    }
}

