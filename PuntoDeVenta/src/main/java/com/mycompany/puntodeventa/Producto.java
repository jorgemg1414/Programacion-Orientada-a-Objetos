/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.puntodeventa;

/**
 *
 * @author jorge
 */

//Un producto del inventario de la tienda.
//Los da de alta el administrador y se guardan en PuntoDeVenta.listaProductos.
public class Producto {

    private String codigo;   //Clave del producto, no se puede repetir, ej. "P01"
    private String nombre;   //Nombre que se muestra, ej. "Refresco 600 ml"
    private double precio;   //Precio de una pieza
    private int existencias; //Piezas que hay en el inventario

    //Constructor: se manda a llamar con new Producto("P01", "Refresco 600 ml", 18.50, 24)
    public Producto(String codigo, String nombre, double precio, int existencias) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.precio = precio;
        this.existencias = existencias;
    }

    //Resta del inventario las piezas que se vendieron. Se usa cuando el pago se aprueba.
    public void descontarExistencias(int cantidad) {
        this.existencias = this.existencias - cantidad;
    }

    /*Getters*/
    public String getCodigo() {
        return codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public double getPrecio() {
        return precio;
    }

    public int getExistencias() {
        return existencias;
    }
}
