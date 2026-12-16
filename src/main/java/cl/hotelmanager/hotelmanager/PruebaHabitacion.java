/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package cl.hotelmanager.hotelmanager;

import cl.hotelmanager.model.Habitacion;
import cl.hotelmanager.repository.HabitacionRepository;

import java.sql.SQLException;
import java.util.List;

public class PruebaHabitacion {

    public static void main(String[] args) {

        HabitacionRepository repository =
                new HabitacionRepository();

        try {

            System.out.println("===== HABITACIONES =====");

            List<Habitacion> habitaciones =
                    repository.obtenerTodos();

            for (Habitacion habitacion : habitaciones) {

                System.out.println(
                        "ID: " + habitacion.getIdHabitacion()
                        + " | Numero: " + habitacion.getNumero()
                        + " | Piso: " + habitacion.getPiso()
                        + " | Estado: " + habitacion.getEstado()
                        + " | ID Tipo: " + habitacion.getIdTipo()
                );
            }

        } catch (SQLException e) {

            System.out.println(
                    "Error de base de datos: " + e.getMessage()
            );
        }
    }
}

