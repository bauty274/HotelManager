/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package cl.hotelmanager.database;

import java.sql.Connection;

public class PruebaConexion {

    public static void main(String[] args) {

        Connection conexion = Conexion.obtenerConexion();

        if (conexion != null) {

            System.out.println("================================");
            System.out.println("HOTELMANAGER");
            System.out.println("Base de datos conectada.");
            System.out.println("================================");

            Conexion.cerrarConexion(conexion);

        } else {

            System.out.println("No se pudo conectar.");
        }
    }
}

