/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.puntodeventa;

/**
 *
 * @author jorge
 */

//Pago con tarjeta de credito o debito.
//Hereda de Pago, o sea que ya trae el monto, el mensaje y los getters.
public class PagoTarjeta extends Pago {

    private String numeroTarjeta; //Los 16 numeros de la tarjeta
    private String titular;       //Nombre que viene en la tarjeta
    private String cvv;           //Los 3 numeros de atras de la tarjeta

    //Constructor: se manda a llamar con new PagoTarjeta(150.0, "1234567812345678", "Ana Lopez", "123")
    public PagoTarjeta(double monto, String numeroTarjeta, String titular, String cvv) {
        //super manda el monto al constructor de la clase Pago
        super(monto);
        //Se quitan los espacios por si escribe el numero como 1234 5678 1234 5678
        this.numeroTarjeta = numeroTarjeta.replace(" ", "");
        this.titular = titular.trim();
        this.cvv = cvv.trim();
    }

    //Version de tarjeta de realizarPago(): revisa los numeros y el titular y arma el comprobante
    @Override
    public boolean realizarPago() {
        if (numeroTarjeta.length() != 16 || !soloNumeros(numeroTarjeta)) {
            mensaje = "El número de tarjeta debe tener 16 dígitos";
            return false;
        }

        if (titular.isEmpty()) {
            mensaje = "Escribe el nombre del titular de la tarjeta";
            return false;
        }

        if (cvv.length() != 3 || !soloNumeros(cvv)) {
            mensaje = "El CVV debe tener 3 dígitos";
            return false;
        }

        //En el comprobante solo se ven los ultimos 4 numeros, como en un ticket de verdad.
        //substring(12) toma desde la posicion 12 hasta el final (las posiciones van de 0 a 15)
        mensaje = "Pago con tarjeta aprobado"
                + "\nTarjeta: **** **** **** " + numeroTarjeta.substring(12)
                + "\nTitular: " + titular
                + "\nTotal: $" + String.format("%.2f", monto);
        return true;
    }

    //Nombre de esta forma de pago; se guarda en la venta y sale en el reporte de ventas
    @Override
    public String getFormaPago() {
        return "Tarjeta";
    }

    //Revisa que el texto tenga puros numeros (sin letras, espacios ni guiones)
    private boolean soloNumeros(String texto) {
        for (int i = 0; i < texto.length(); i++) {
            if (!Character.isDigit(texto.charAt(i))) {
                return false;
            }
        }
        return true;
    }
}
