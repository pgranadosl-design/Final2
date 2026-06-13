/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Pojos;

import java.math.BigDecimal;

/**
 *
 * @author Paul Granados
 */
public class PojoReservacion {
     private int reservacion;
    private String nombre;
    private BigDecimal monto;

    public int getReservacion() {
        return reservacion;
    }

    public void setReservacion(int reservacion) {
        this.reservacion = reservacion;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public BigDecimal getMonto() {
        return monto;
    }

    public void setMonto(BigDecimal monto) {
        this.monto = monto;
    }
}

