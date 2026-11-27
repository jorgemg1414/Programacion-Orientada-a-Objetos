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

//Un renglon de la cesta: un producto y cuantas piezas lleva
public class ItemCesta {

    private Producto producto; //Producto que se va a comprar
    private int cantidad;      //Cuantas piezas lleva

    //Constructor
    public ItemCesta(Producto producto, int cantidad) {
        this.producto = producto;
        this.cantidad = cantidad;
    }

    //Precio por cantidad
    public double getSubtotal() {
        return producto.getPrecio() * cantidad;
    }

    //Suma piezas si se vuelve a agregar el mismo producto
    public void sumarCantidad(int cantidad) {
        this.cantidad = this.cantidad + cantidad;
    }

    //Getters
    public Producto getProducto() {
        return producto;
    }

    public int getCantidad() {
        return cantidad;
    }
}
