/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.puntodeventa;

/**
 *
 * @author jorge
 */

//Pago con una cuenta de PayPal.
//Hereda de Pago, o sea que ya trae el monto, el mensaje y los getters.
public class PagoPayPal extends Pago {

    private String correo; //Correo de la cuenta de PayPal

    //Constructor: se manda a llamar con new PagoPayPal(150.0, "ana@correo.com")
    public PagoPayPal(double monto, String correo) {
        //super manda el monto al constructor de la clase Pago
        super(monto);
        this.correo = correo.trim();
    }

    //Version de PayPal de realizarPago(): revisa el correo y arma el comprobante
    @Override
    public boolean realizarPago() {
        //Revision sencilla: un correo necesita una @ y un punto, ej. nombre@correo.com
        if (!correo.contains("@") || !correo.contains(".")) {
            mensaje = "Escribe un correo válido, por ejemplo nombre@correo.com";
            return false;
        }

        mensaje = "Pago con PayPal aprobado"
                + "\nCuenta: " + correo
                + "\nTotal: $" + String.format("%.2f", monto);
        return true;
    }

    //Nombre de esta forma de pago; se guarda en la venta y sale en el reporte de ventas
    @Override
    public String getFormaPago() {
        return "PayPal";
    }
}
