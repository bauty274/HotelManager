/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package cl.hotelmanager.database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexion {

    // Datos de conexión
    private static final String URL =
            "jdbc:mariadb://localhost:3307/hotelmanager";

    private static final String USER = "root";
    private static final String PASSWORD = "";

    // Obtener conexión con la base de datos
    public static Connection obtenerConexion() {

        try {
            Connection conexion = DriverManager.getConnection(
                    URL, USER, PASSWORD
            );

            System.out.println("Conexion exitosa con HotelManager.");

            return conexion;

        } catch (SQLException e) {

            System.out.println("Error al conectar con la base de datos:");
            System.out.println(e.getMessage());

            return null;
        }
    }

    // Cerrar conexión
    public static void cerrarConexion(Connection conexion) {

        if (conexion != null) {

            try {
                conexion.close();
                System.out.println("Conexion cerrada correctamente.");

            } catch (SQLException e) {
                System.out.println("Error al cerrar conexion: "
                        + e.getMessage());
            }
        }
    }
}

