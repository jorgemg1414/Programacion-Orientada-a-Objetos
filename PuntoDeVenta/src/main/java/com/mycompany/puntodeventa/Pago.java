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

//Clase padre (abstracta) de las formas de pago
public abstract class Pago {

    //protected: las hijas los usan directo
    protected double monto;   //Total que se va a cobrar
    protected String mensaje; //Comprobante o motivo del rechazo

    //Constructor
    public Pago(double monto) {
        //Se redondea a centavos (2 decimales)
        this.monto = Math.round(monto * 100) / 100.0;
        this.mensaje = "";
    }

    //Metodo abstracto: cada forma de pago revisa sus datos a su manera
    public abstract boolean realizarPago();

    //Metodo abstracto: nombre de la forma de pago
    public abstract String getFormaPago();

    //Getters
    public double getMonto() {
        return monto;
    }

    public String getMensaje() {
        return mensaje;
    }
}
