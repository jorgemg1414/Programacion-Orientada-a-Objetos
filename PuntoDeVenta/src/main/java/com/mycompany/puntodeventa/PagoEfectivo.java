/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.puntodeventa;

/**
 *
 * @author jorge
 */

//Pago en efectivo. Hereda de Pago y ademas calcula el cambio.
public class PagoEfectivo extends Pago {

    private double dineroRecibido; //Con cuanto paga el cliente, ej. un billete de 200
    private double cambio;         //Lo que se le regresa al cliente (se calcula en realizarPago)

    //Constructor: se manda a llamar con new PagoEfectivo(150.0, 200)
    public PagoEfectivo(double monto, double dineroRecibido) {
        //super manda el monto al constructor de la clase Pago
        super(monto);
        this.dineroRecibido = dineroRecibido;
        this.cambio = 0;
    }

    //Version de efectivo de realizarPago(): revisa que alcance el dinero y calcula el cambio
    @Override
    public boolean realizarPago() {
        if (dineroRecibido < monto) {
            mensaje = "El efectivo no alcanza, faltan $" + String.format("%.2f", monto - dineroRecibido);
            return false;
        }

        cambio = dineroRecibido - monto;
        mensaje = "Pago en efectivo aprobado"
                + "\nRecibido: $" + String.format("%.2f", dineroRecibido)
                + "\nTotal: $" + String.format("%.2f", monto)
                + "\nCambio: $" + String.format("%.2f", cambio);
        return true;
    }

    //Nombre de esta forma de pago; se guarda en la venta y sale en el reporte de ventas
    @Override
    public String getFormaPago() {
        return "Efectivo";
    }

    //Regresa el cambio que se le da al cliente (vale 0 hasta que el pago se aprueba)
    public double getCambio() {
        return cambio;
    }
}
