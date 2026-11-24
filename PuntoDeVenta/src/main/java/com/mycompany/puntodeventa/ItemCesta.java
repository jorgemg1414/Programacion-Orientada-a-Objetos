/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.puntodeventa;

/**
 *
 * @author jorge
 */

//Un renglon de la cesta: que producto lleva el cliente y cuantas piezas.
//Ej. "Refresco 600 ml" x 3 piezas -> subtotal $55.50
public class ItemCesta {

    private Producto producto; //Producto que se va a comprar
    private int cantidad;      //Cuantas piezas de ese producto lleva

    //Constructor: se manda a llamar con new ItemCesta(producto, 3)
    public ItemCesta(Producto producto, int cantidad) {
        this.producto = producto;
        this.cantidad = cantidad;
    }

    //Lo que cuesta este renglon: precio de una pieza por la cantidad
    public double getSubtotal() {
        return producto.getPrecio() * cantidad;
    }

    //Suma mas piezas cuando el cliente vuelve a agregar el mismo producto
    public void sumarCantidad(int cantidad) {
        this.cantidad = this.cantidad + cantidad;
    }

    /*Getters: regresan el valor de los atributos (son private, por eso se necesitan)*/
    //Regresa el producto de este renglon
    public Producto getProducto() {
        return producto;
    }

    //Regresa cuantas piezas lleva de ese producto
    public int getCantidad() {
        return cantidad;
    }
}
