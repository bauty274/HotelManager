/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package cl.hotelmanager.dao;

import cl.hotelmanager.database.Conexion;
import cl.hotelmanager.model.Cliente;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ClienteDAOImpl implements ClienteDAO {

    @Override
    public boolean insertar(Cliente cliente) throws SQLException {

        String sql = "INSERT INTO CLIENTE "
                + "(rut, nombre, apellido, correo, telefono) "
                + "VALUES (?, ?, ?, ?, ?)";

        try (Connection conexion = obtenerConexion();
             PreparedStatement ps = conexion.prepareStatement(sql)) {

            ps.setString(1, cliente.getRut());
            ps.setString(2, cliente.getNombre());
            ps.setString(3, cliente.getApellido());
            ps.setString(4, cliente.getCorreo());
            ps.setString(5, cliente.getTelefono());

            return ps.executeUpdate() > 0;
        }
    }

    @Override
    public List<Cliente> listarTodos() throws SQLException {

        List<Cliente> clientes = new ArrayList<>();

        String sql = "SELECT * FROM CLIENTE ORDER BY id_cliente";

        try (Connection conexion = obtenerConexion();
             PreparedStatement ps = conexion.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                Cliente cliente = new Cliente(
                        rs.getInt("id_cliente"),
                        rs.getString("rut"),
                        rs.getString("nombre"),
                        rs.getString("apellido"),
                        rs.getString("correo"),
                        rs.getString("telefono")
                );

                clientes.add(cliente);
            }
        }

        return clientes;
    }

    @Override
    public Cliente buscarPorId(int id) throws SQLException {

        String sql = "SELECT * FROM CLIENTE WHERE id_cliente = ?";

        try (Connection conexion = obtenerConexion();
             PreparedStatement ps = conexion.prepareStatement(sql)) {

            ps.setInt(1, id);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {

                    return new Cliente(
                            rs.getInt("id_cliente"),
                            rs.getString("rut"),
                            rs.getString("nombre"),
                            rs.getString("apellido"),
                            rs.getString("correo"),
                            rs.getString("telefono")
                    );
                }
            }
        }

        return null;
    }

    @Override
    public boolean actualizar(Cliente cliente) throws SQLException {

        String sql = "UPDATE CLIENTE SET rut = ?, nombre = ?, "
                + "apellido = ?, correo = ?, telefono = ? "
                + "WHERE id_cliente = ?";

        try (Connection conexion = obtenerConexion();
             PreparedStatement ps = conexion.prepareStatement(sql)) {

            ps.setString(1, cliente.getRut());
            ps.setString(2, cliente.getNombre());
            ps.setString(3, cliente.getApellido());
            ps.setString(4, cliente.getCorreo());
            ps.setString(5, cliente.getTelefono());
            ps.setInt(6, cliente.getId());

            return ps.executeUpdate() > 0;
        }
    }

    @Override
    public boolean eliminar(int id) throws SQLException {

        String sql = "DELETE FROM CLIENTE WHERE id_cliente = ?";

        try (Connection conexion = obtenerConexion();
             PreparedStatement ps = conexion.prepareStatement(sql)) {

            ps.setInt(1, id);

            return ps.executeUpdate() > 0;
        }
    }

    private Connection obtenerConexion() throws SQLException {

        Connection conexion = Conexion.obtenerConexion();

        if (conexion == null) {
            throw new SQLException(
                    "No fue posible establecer la conexion con MariaDB."
            );
        }

        return conexion;
    }
}

