/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package cl.hotelmanager.hotelmanager;

import cl.hotelmanager.model.Cliente;
import cl.hotelmanager.repository.ClienteRepository;

import java.sql.SQLException;
import java.util.List;

public class PruebaCliente {

    public static void main(String[] args) {

        ClienteRepository repository = new ClienteRepository();

        try {

            // =====================================
            // PRUEBA 1: INSERTAR CLIENTE
            // =====================================

            System.out.println("===== PRUEBA INSERTAR =====");

            Cliente nuevoCliente = new Cliente(
                    0,
                    "66666666-6",
                    "Roberto",
                    "Silva",
                    "roberto@gmail.com",
                    "966123456"
            );

            boolean insertado = repository.registrar(nuevoCliente);

            if (insertado) {
                System.out.println("Cliente insertado correctamente.");
            } else {
                System.out.println("No se pudo insertar el cliente.");
                return;
            }

            // Buscamos el cliente recién insertado
            // para obtener su ID generado por MariaDB.

            List<Cliente> clientes = repository.obtenerTodos();

            Cliente clientePrueba = null;

            for (Cliente cliente : clientes) {
                if (cliente.getRut().equals("66666666-6")) {
                    clientePrueba = cliente;
                    break;
                }
            }

            if (clientePrueba == null) {
                System.out.println("No se encontro el cliente de prueba.");
                return;
            }

            System.out.println("ID generado: "
                    + clientePrueba.getId());

            // =====================================
            // PRUEBA 2: ACTUALIZAR CLIENTE
            // =====================================

            System.out.println("\n===== PRUEBA ACTUALIZAR =====");

            clientePrueba.setCorreo("roberto.silva@gmail.com");
            clientePrueba.setTelefono("977123456");

            boolean actualizado = repository.modificar(clientePrueba);

            if (actualizado) {
                System.out.println("Cliente actualizado correctamente.");
                System.out.println("Nuevo correo: "
                        + clientePrueba.getCorreo());
            } else {
                System.out.println("No se pudo actualizar el cliente.");
            }

            // =====================================
            // PRUEBA 3: ELIMINAR CLIENTE
            // =====================================

            System.out.println("\n===== PRUEBA ELIMINAR =====");

            boolean eliminado = repository.eliminar(
                    clientePrueba.getId()
            );

            if (eliminado) {
                System.out.println("Cliente eliminado correctamente.");
            } else {
                System.out.println("No se pudo eliminar el cliente.");
            }

            // =====================================
            // COMPROBACION FINAL
            // =====================================

            System.out.println("\n===== COMPROBACION FINAL =====");

            Cliente resultado = repository.obtenerPorId(
                    clientePrueba.getId()
            );

            if (resultado == null) {
                System.out.println(
                        "Correcto: el cliente de prueba ya no existe."
                );
            } else {
                System.out.println(
                        "El cliente todavia existe en la base de datos."
                );
            }

        } catch (SQLException e) {

            System.out.println("Error de base de datos: "
                    + e.getMessage());

        } catch (IllegalArgumentException e) {

            System.out.println("Error de validacion: "
                    + e.getMessage());
        }
    }
}

