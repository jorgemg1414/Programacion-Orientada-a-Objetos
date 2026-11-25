/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.puntodeventa;

/**
 *
 * @author jorge
 */

/*Clase BASE (o padre) de las formas de pago.
 * Es abstracta: no se puede hacer new Pago(...), solo new PagoTarjeta(...),
 * new PagoPayPal(...) o new PagoEfectivo(...).
 * Es una simulacion: no se cobra dinero de verdad.
 */
public abstract class Pago {

    //protected: las clases hijas los pueden usar directo, sin getters
    protected double monto;   //Total que se va a cobrar
    protected String mensaje; //Lo que paso con el pago: el comprobante si se aprobo o el motivo si se rechazo

    //Constructor: las clases hijas lo mandan a llamar con super(monto)
    public Pago(double monto) {
        //Se redondea a centavos porque los double no guardan exactos algunos decimales:
        //1.10 * 3 da 3.3000000000000003, y sin redondear un pago exacto de $3.30 "no alcanzaria"
        this.monto = Math.round(monto * 100) / 100.0;
        this.mensaje = "";
    }

    /*Metodo abstracto: aqui solo se declara, sin cuerpo.
     * Cada forma de pago lo escribe a su manera con @Override:
     * revisa sus datos, deja el resultado en mensaje y regresa
     * true si el pago se aprobo o false si se rechazo.
     */
    public abstract boolean realizarPago();

    /*Otro metodo abstracto: cada forma de pago regresa su nombre ("Tarjeta", "PayPal" o "Efectivo").
     * La clase Venta lo usa para guardar como se pago, sin preguntar de que tipo es el pago (polimorfismo).
     */
    public abstract String getFormaPago();

    /*Getters: los usan las clases que no son hijas, como la ventana de pago*/
    //Regresa el total que se cobra
    public double getMonto() {
        return monto;
    }

    //Regresa el comprobante (si se aprobo) o el motivo del rechazo; se llena en realizarPago()
    public String getMensaje() {
        return mensaje;
    }
}
