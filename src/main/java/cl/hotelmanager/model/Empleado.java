/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package cl.hotelmanager.model;

public class Empleado extends Persona implements Validable {

    private String cargo;

    public Empleado() {
    }

    public Empleado(int id, String rut, String nombre,
                    String apellido, String correo, String cargo) {

        super(id, rut, nombre, apellido, correo);
        this.cargo = cargo;
    }

    @Override
    public String obtenerTipoPersona() {
        return "Empleado";
    }

    @Override
    public boolean validar() {
        return rut != null && !rut.trim().isEmpty()
                && nombre != null && !nombre.trim().isEmpty()
                && apellido != null && !apellido.trim().isEmpty()
                && correo != null && correo.contains("@")
                && cargo != null && !cargo.trim().isEmpty();
    }

    public String getCargo() {
        return cargo;
    }

    public void setCargo(String cargo) {
        this.cargo = cargo;
    }

    @Override
    public String toString() {
        return nombre + " " + apellido + " - " + cargo;
    }
}

