/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package cl.hotelmanager.hotelmanager;

import cl.hotelmanager.model.TipoHabitacion;
import cl.hotelmanager.repository.TipoHabitacionRepository;

import java.sql.SQLException;
import java.util.List;

public class PruebaTipoHabitacion {

    public static void main(String[] args) {

        TipoHabitacionRepository repository =
                new TipoHabitacionRepository();

        try {

            System.out.println("===== TIPOS DE HABITACION =====");

            List<TipoHabitacion> tipos = repository.obtenerTodos();

            for (TipoHabitacion tipo : tipos) {

                System.out.println(
                        "ID: " + tipo.getIdTipo()
                        + " | Tipo: " + tipo.getNombreTipo()
                        + " | Capacidad: " + tipo.getCapacidad()
                        + " | Precio: $" + tipo.getPrecioBase()
                );
            }

        } catch (SQLException e) {

            System.out.println(
                    "Error de base de datos: " + e.getMessage()
            );
        }
    }
}

