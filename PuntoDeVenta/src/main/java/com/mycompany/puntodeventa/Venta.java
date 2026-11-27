/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.puntodeventa;

import java.time.*;
import java.time.format.*;

/**
 *
 * @author Jorge Martin Gomez
 * @author Oscar Jesus Martin Valencia
 * @author Edgar Froylan Gallegos Ortiz
 * @author Roberto Gonzalez Vazquez
 */

//Una venta ya pagada (se usa en el reporte de ventas)
public class Venta {

    //static: un solo contador para todas las ventas
    private static int siguienteFolio = 1;

    private int folio;          //Numero de la venta
    private String fecha;       //Dia y hora de la venta
    private Cliente cliente;    //Quien compro
    private String formaPago;   //Tarjeta, PayPal o Efectivo
    private int piezas;         //Piezas vendidas
    private double total;       //Lo que se cobro

    //Constructor
    public Venta(Cliente cliente, Pago pago) {
        this.folio = siguienteFolio;
        siguienteFolio++; //Para la siguiente venta

        //Fecha y hora de este momento, ej. 26/11/2026 13:37
        this.fecha = LocalDateTime.now().format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm"));

        this.cliente = cliente;
        //Polimorfismo: cada tipo de pago regresa su nombre
        this.formaPago = pago.getFormaPago();
        this.piezas = cliente.getCesta().getTotalPiezas();
        this.total = pago.getMonto();
    }

    //Getters
    public int getFolio() {
        return folio;
    }

    public String getFecha() {
        return fecha;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public String getFormaPago() {
        return formaPago;
    }

    public int getPiezas() {
        return piezas;
    }

    public double getTotal() {
        return total;
    }
}
