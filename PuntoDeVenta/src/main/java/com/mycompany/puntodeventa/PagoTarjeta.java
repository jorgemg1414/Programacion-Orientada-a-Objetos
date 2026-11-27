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

//Pago con tarjeta, hija de Pago
public class PagoTarjeta extends Pago {

    private String numeroTarjeta; //Los 16 numeros de la tarjeta
    private String titular;       //Nombre que viene en la tarjeta
    private String cvv;           //Los 3 numeros de atras de la tarjeta

    //Constructor
    public PagoTarjeta(double monto, String numeroTarjeta, String titular, String cvv) {
        //Llama al constructor de Pago
        super(monto);
        //trim() quita los espacios de las orillas
        this.numeroTarjeta = numeroTarjeta.trim();
        this.titular = titular.trim();
        this.cvv = cvv.trim();
    }

    //Revisa los datos de la tarjeta
    @Override
    public boolean realizarPago() {
        if (numeroTarjeta.length() != 16) {
            mensaje = "El número de tarjeta debe tener 16 dígitos";
            return false;
        }

        if (titular.isEmpty()) {
            mensaje = "Escribe el nombre del titular de la tarjeta";
            return false;
        }

        if (cvv.length() != 3) {
            mensaje = "El CVV debe tener 3 dígitos";
            return false;
        }

        //En el comprobante solo se ven los ultimos 4 numeros
        mensaje = "Pago con tarjeta aprobado"
                + "\nTarjeta: **** **** **** " + numeroTarjeta.substring(12)
                + "\nTitular: " + titular
                + "\nTotal: $" + String.format("%.2f", monto);
        return true;
    }

    //Nombre de la forma de pago
    @Override
    public String getFormaPago() {
        return "Tarjeta";
    }
}
