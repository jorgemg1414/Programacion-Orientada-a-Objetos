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

//Pago con PayPal, hija de Pago
public class PagoPayPal extends Pago {

    private String correo; //Correo de la cuenta de PayPal

    //Constructor
    public PagoPayPal(double monto, String correo) {
        //Llama al constructor de Pago
        super(monto);
        this.correo = correo.trim();
    }

    //Revisa el correo
    @Override
    public boolean realizarPago() {
        //El correo debe tener @ y punto
        if (!correo.contains("@") || !correo.contains(".")) {
            mensaje = "Escribe un correo válido, por ejemplo nombre@correo.com";
            return false;
        }

        mensaje = "Pago con PayPal aprobado"
                + "\nCuenta: " + correo
                + "\nTotal: $" + String.format("%.2f", monto);
        return true;
    }

    //Nombre de la forma de pago
    @Override
    public String getFormaPago() {
        return "PayPal";
    }
}
