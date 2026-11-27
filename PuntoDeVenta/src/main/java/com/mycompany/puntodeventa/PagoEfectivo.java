/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.puntodeventa;

/**
 *
 * @author Jorge Martin Gomez
 * @author Oscar Jesus Martin Valencia
 * @author Edgar Froylan Gallegos Ortiz
 * @author Roberto Gonzalez Vazquez
 */

//Pago en efectivo, hija de Pago
public class PagoEfectivo extends Pago {

    private double dineroRecibido; //Con cuanto paga el cliente

    //Constructor
    public PagoEfectivo(double monto, double dineroRecibido) {
        //Llama al constructor de Pago
        super(monto);
        this.dineroRecibido = dineroRecibido;
    }

    //Revisa que alcance el dinero y calcula el cambio
    @Override
    public boolean realizarPago() {
        if (dineroRecibido < monto) {
            mensaje = "El efectivo no alcanza, faltan $" + String.format("%.2f", monto - dineroRecibido);
            return false;
        }

        double cambio = dineroRecibido - monto; //Lo que se le regresa al cliente
        mensaje = "Pago en efectivo aprobado"
                + "\nRecibido: $" + String.format("%.2f", dineroRecibido)
                + "\nTotal: $" + String.format("%.2f", monto)
                + "\nCambio: $" + String.format("%.2f", cambio);
        return true;
    }

    //Nombre de la forma de pago
    @Override
    public String getFormaPago() {
        return "Efectivo";
    }
}
