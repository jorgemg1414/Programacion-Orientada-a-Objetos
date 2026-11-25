/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.puntodeventa;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 *
 * @author jorge
 */

/*Una venta que ya se pago: quien compro, cuando, como pago, cuantas piezas y cuanto se cobro.
 * Se crea en la ventana de pago cuando el pago se aprueba y se guarda en PuntoDeVenta.listaVentas.
 * Con esa lista el administrador ve el reporte de ventas (J_ReporteVentas).
 */
public class Venta {

    /*static: este contador es UNO SOLO para todas las ventas, no uno por cada venta.
     * Cada venta nueva toma el numero que sigue, asi los folios no se repiten
     * (igual que porcentajeDescuento de ClienteHabitual en el Hotel Nodora, que es el mismo para todos).
     */
    private static int siguienteFolio = 1;

    private int folio;          //Numero de la venta: 1, 2, 3...
    private String fecha;       //Dia y hora en que se pago, ej. "25/11/2026 10:35"
    private Cliente cliente;    //Quien compro
    private String formaPago;   //"Tarjeta", "PayPal" o "Efectivo"
    private int piezas;         //Cuantas piezas se llevo en total
    /*Lo que se cobro. Se guarda aqui al momento de pagar (igual que precioPorNoche en la
     * Reservacion del Hotel Nodora) para que la venta no cambie aunque despues cambien los precios.
     */
    private double total;

    /*Constructor: se manda a llamar con new Venta(cliente, pago) cuando el pago ya se aprobo.
     * Tiene que ser ANTES de confirmarCompra(), porque confirmarCompra() vacia la cesta
     * y ya no se podrian contar las piezas.
     */
    public Venta(Cliente cliente, Pago pago) {
        this.folio = siguienteFolio;
        siguienteFolio++; //La siguiente venta tendra el numero que sigue

        //LocalDateTime.now() es la fecha y hora de la computadora en este momento.
        //ofPattern dice como escribirla: dia/mes/año hora:minutos
        this.fecha = LocalDateTime.now().format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm"));

        this.cliente = cliente;
        //Polimorfismo: no se pregunta de que tipo es el pago, cada hija regresa su propio nombre
        this.formaPago = pago.getFormaPago();
        this.piezas = cliente.getCesta().getTotalPiezas();
        this.total = pago.getMonto();
    }

    /*Getters: regresan el valor de los atributos (son private, por eso se necesitan)*/
    //Regresa el numero de la venta
    public int getFolio() {
        return folio;
    }

    //Regresa el dia y la hora de la venta
    public String getFecha() {
        return fecha;
    }

    //Regresa el cliente que compro
    public Cliente getCliente() {
        return cliente;
    }

    //Regresa como se pago: "Tarjeta", "PayPal" o "Efectivo"
    public String getFormaPago() {
        return formaPago;
    }

    //Regresa cuantas piezas se vendieron en esta venta
    public int getPiezas() {
        return piezas;
    }

    //Regresa lo que se cobro en esta venta
    public double getTotal() {
        return total;
    }
}
