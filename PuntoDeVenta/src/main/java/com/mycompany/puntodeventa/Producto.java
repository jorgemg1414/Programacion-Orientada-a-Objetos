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
    /*Categoria del producto: "Bebidas", "Botanas", "Galletas", "Lácteos" o "Panadería".
     * El administrador la elige en el combo del alta y la tienda la usa en el menu de la izquierda
     * para mostrar solo los productos de esa categoria.
     */
    private String categoria;
    private double precio;   //Precio de una pieza
    private int existencias; //Piezas que hay en el inventario
    private int vendidos;    //Piezas que se han vendido en total; el reporte lo usa para saber cual es el mas vendido
    /*Nombre del archivo de su foto, ej. "refresco.png". Las fotos estan en la carpeta
     * src/main/resources/imagenes del proyecto y la tienda la muestra al seleccionar el producto.
     */
    private String imagen;

    //Constructor: se manda a llamar con new Producto("P01", "Refresco 600 ml", "Bebidas", 18.50, 24, "refresco.png")
    public Producto(String codigo, String nombre, String categoria, double precio, int existencias, String imagen) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.categoria = categoria;
        this.precio = precio;
        this.existencias = existencias;
        this.vendidos = 0; //Un producto nuevo todavia no tiene ventas
        this.imagen = imagen;
    }

    //Resta del inventario las piezas que se vendieron y las suma a las vendidas.
    //Se usa cuando el pago se aprueba.
    public void descontarExistencias(int cantidad) {
        this.existencias = this.existencias - cantidad;
        this.vendidos = this.vendidos + cantidad;
    }

    //Suma piezas al inventario cuando el administrador resurte el producto
    public void agregarExistencias(int cantidad) {
        this.existencias = this.existencias + cantidad;
    }

    /*Regresa como esta el producto en el inventario, para la columna Estado del administrador:
     * "Agotado" si ya no hay piezas, "Por agotarse" si quedan 5 o menos y "Disponible" si hay mas.
     */
    public String getEstado() {
        if (existencias == 0) {
            return "Agotado";
        } else if (existencias <= 5) {
            return "Por agotarse";
        } else {
            return "Disponible";
        }
    }

    /*Getters: regresan el valor de los atributos (son private, por eso se necesitan)*/
    //Regresa el codigo del producto
    public String getCodigo() {
        return codigo;
    }

    //Regresa el nombre del producto
    public String getNombre() {
        return nombre;
    }

    //Regresa la categoria del producto, ej. "Bebidas"
    public String getCategoria() {
        return categoria;
    }

    //Regresa el precio de una pieza
    public double getPrecio() {
        return precio;
    }

    //Regresa cuantas piezas hay en el inventario
    public int getExistencias() {
        return existencias;
    }

    //Regresa cuantas piezas se han vendido de este producto
    public int getVendidos() {
        return vendidos;
    }

    //Regresa el nombre del archivo de la foto del producto
    public String getImagen() {
        return imagen;
    }
}
