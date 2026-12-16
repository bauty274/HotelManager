/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package cl.hotelmanager.model;

import java.time.LocalDate;

public class Reserva implements Validable {

    private int idReserva;
    private LocalDate fechaReserva;
    private LocalDate fechaEntrada;
    private LocalDate fechaSalida;
    private String estado;
    private double precioNoche;
    private int idCliente;
    private int idHabitacion;
    private int idEmpleado;

    public Reserva() {
    }

    public Reserva(int idReserva, LocalDate fechaReserva,
                   LocalDate fechaEntrada, LocalDate fechaSalida,
                   String estado, double precioNoche,
                   int idCliente, int idHabitacion, int idEmpleado) {

        this.idReserva = idReserva;
        this.fechaReserva = fechaReserva;
        this.fechaEntrada = fechaEntrada;
        this.fechaSalida = fechaSalida;
        this.estado = estado;
        this.precioNoche = precioNoche;
        this.idCliente = idCliente;
        this.idHabitacion = idHabitacion;
        this.idEmpleado = idEmpleado;
    }

    @Override
    public boolean validar() {
        return fechaReserva != null
                && fechaEntrada != null
                && fechaSalida != null
                && fechaSalida.isAfter(fechaEntrada)
                && precioNoche >= 0
                && idCliente > 0
                && idHabitacion > 0
                && idEmpleado > 0
                && estado != null
                && (estado.equals("Pendiente")
                || estado.equals("Confirmada")
                || estado.equals("Cancelada")
                || estado.equals("Finalizada"));
    }

    public int getIdReserva() {
        return idReserva;
    }

    public void setIdReserva(int idReserva) {
        this.idReserva = idReserva;
    }

    public LocalDate getFechaReserva() {
        return fechaReserva;
    }

    public void setFechaReserva(LocalDate fechaReserva) {
        this.fechaReserva = fechaReserva;
    }

    public LocalDate getFechaEntrada() {
        return fechaEntrada;
    }

    public void setFechaEntrada(LocalDate fechaEntrada) {
        this.fechaEntrada = fechaEntrada;
    }

    public LocalDate getFechaSalida() {
        return fechaSalida;
    }

    public void setFechaSalida(LocalDate fechaSalida) {
        this.fechaSalida = fechaSalida;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public double getPrecioNoche() {
        return precioNoche;
    }

    public void setPrecioNoche(double precioNoche) {
        this.precioNoche = precioNoche;
    }

    public int getIdCliente() {
        return idCliente;
    }

    public void setIdCliente(int idCliente) {
        this.idCliente = idCliente;
    }

    public int getIdHabitacion() {
        return idHabitacion;
    }

    public void setIdHabitacion(int idHabitacion) {
        this.idHabitacion = idHabitacion;
    }

    public int getIdEmpleado() {
        return idEmpleado;
    }

    public void setIdEmpleado(int idEmpleado) {
        this.idEmpleado = idEmpleado;
    }
}

