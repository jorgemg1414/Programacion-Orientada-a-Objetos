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

//Un producto del inventario
public class Producto {

    private String codigo;    //Clave del producto (no se repite)
    private String nombre;    //Nombre del producto
    private String categoria; //Categoria, ej. "Bebidas"
    private double precio;    //Precio de una pieza
    private int existencias;  //Piezas en el inventario
    private String imagen;    //Archivo de la foto, ej. "refresco.png"

    //Constructor
    public Producto(String codigo, String nombre, String categoria, double precio, int existencias, String imagen) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.categoria = categoria;
        this.precio = precio;
        this.existencias = existencias;
        this.imagen = imagen;
    }

    //Resta las piezas que se vendieron
    public void descontarExistencias(int cantidad) {
        this.existencias = this.existencias - cantidad;
    }

    //Suma piezas cuando se resurte
    public void agregarExistencias(int cantidad) {
        this.existencias = this.existencias + cantidad;
    }

    //Getters
    public String getCodigo() {
        return codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public String getCategoria() {
        return categoria;
    }

    public double getPrecio() {
        return precio;
    }

    public int getExistencias() {
        return existencias;
    }

    public String getImagen() {
        return imagen;
    }
}
