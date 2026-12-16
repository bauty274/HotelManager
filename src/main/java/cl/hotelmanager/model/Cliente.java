/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package cl.hotelmanager.model;

public class Cliente extends Persona implements Validable {

    private String telefono;

    public Cliente() {
    }

    public Cliente(int id, String rut, String nombre,
                   String apellido, String correo, String telefono) {

        super(id, rut, nombre, apellido, correo);
        this.telefono = telefono;
    }

    @Override
    public String obtenerTipoPersona() {
        return "Cliente";
    }

    @Override
    public boolean validar() {
        return rut != null && !rut.trim().isEmpty()
                && nombre != null && !nombre.trim().isEmpty()
                && apellido != null && !apellido.trim().isEmpty()
                && correo != null && correo.contains("@")
                && telefono != null && !telefono.trim().isEmpty();
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    @Override
    public String toString() {
        return nombre + " " + apellido;
    }
}

