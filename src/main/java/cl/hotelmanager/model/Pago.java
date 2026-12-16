/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package cl.hotelmanager.model;

import java.time.LocalDate;

public class Pago implements Validable {

    private int idPago;
    private LocalDate fechaPago;
    private double monto;
    private String metodoPago;
    private String estado;
    private int idReserva;

    public Pago() {
    }

    public Pago(int idPago, LocalDate fechaPago, double monto,
                String metodoPago, String estado, int idReserva) {
        this.idPago = idPago;
        this.fechaPago = fechaPago;
        this.monto = monto;
        this.metodoPago = metodoPago;
        this.estado = estado;
        this.idReserva = idReserva;
    }

    @Override
    public boolean validar() {
        return fechaPago != null
                && monto > 0
                && metodoPago != null
                && (metodoPago.equals("Efectivo")
                || metodoPago.equals("Transferencia")
                || metodoPago.equals("Tarjeta"))
                && estado != null
                && (estado.equals("Pendiente")
                || estado.equals("Pagado")
                || estado.equals("Rechazado"))
                && idReserva > 0;
    }

    public int getIdPago() {
        return idPago;
    }

    public void setIdPago(int idPago) {
        this.idPago = idPago;
    }

    public LocalDate getFechaPago() {
        return fechaPago;
    }

    public void setFechaPago(LocalDate fechaPago) {
        this.fechaPago = fechaPago;
    }

    public double getMonto() {
        return monto;
    }

    public void setMonto(double monto) {
        this.monto = monto;
    }

    public String getMetodoPago() {
        return metodoPago;
    }

    public void setMetodoPago(String metodoPago) {
        this.metodoPago = metodoPago;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public int getIdReserva() {
        return idReserva;
    }

    public void setIdReserva(int idReserva) {
        this.idReserva = idReserva;
    }
}

