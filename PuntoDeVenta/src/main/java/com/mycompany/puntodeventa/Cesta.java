/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.puntodeventa;

import java.util.ArrayList;

/**
 *
 * @author jorge
 */

//Cesta de compras de un cliente. Guarda lo que va a comprar como renglones (ItemCesta).
//Agregar a la cesta NO descuenta del inventario; eso pasa hasta que el pago se aprueba.
public class Cesta {

    private ArrayList<ItemCesta> items = new ArrayList<>(); //Renglones de la cesta

    /*Agrega piezas de un producto a la cesta.
     * Si el producto ya estaba en la cesta solo le suma la cantidad (no repite el renglon).
     * Regresa false si la cantidad es 0 o negativa, o si no hay suficientes existencias
     * contando lo que ya estaba en la cesta.
     */
    public boolean agregarProducto(Producto producto, int cantidad) {
        if (cantidad <= 0) {
            return false;
        }

        //Primero se busca si el producto ya esta en la cesta
        for (int i = 0; i < items.size(); i++) {
            ItemCesta contenedor = items.get(i);

            if (contenedor.getProducto().getCodigo().equals(producto.getCodigo())) {
                if (contenedor.getCantidad() + cantidad > producto.getExistencias()) {
                    return false;
                }
                contenedor.sumarCantidad(cantidad);
                return true;
            }
        }

        //Si llego aqui es porque el producto no estaba en la cesta: se agrega un renglon nuevo
        if (cantidad > producto.getExistencias()) {
            return false;
        }
        items.add(new ItemCesta(producto, cantidad));
        return true;
    }

    //Quita un renglon completo. posicion empieza en 0, igual que los renglones de una tabla
    public void quitarProducto(int posicion) {
        items.remove(posicion);
    }

    //Suma los subtotales de todos los renglones
    public double getTotal() {
        double total = 0;
        for (int i = 0; i < items.size(); i++) {
            total = total + items.get(i).getSubtotal();
        }
        return total;
    }

    //Suma las piezas de todos los renglones, ej. 2 refrescos y 1 leche = 3 piezas.
    //La venta lo usa para guardar cuantas piezas se llevo el cliente
    public int getTotalPiezas() {
        int piezas = 0;
        for (int i = 0; i < items.size(); i++) {
            piezas = piezas + items.get(i).getCantidad();
        }
        return piezas;
    }

    //true si la cesta no tiene nada (sirve para no dejar pagar una cesta vacia)
    public boolean estaVacia() {
        return items.isEmpty();
    }

    //Quita todo lo que hay en la cesta sin comprar nada
    public void vaciar() {
        items.clear();
    }

    //Se usa cuando el pago se aprueba: resta del inventario lo que se compro y deja la cesta vacia
    public void confirmarCompra() {
        for (int i = 0; i < items.size(); i++) {
            ItemCesta contenedor = items.get(i);
            contenedor.getProducto().descontarExistencias(contenedor.getCantidad());
        }
        vaciar();
    }

    //Regresa los renglones para mostrarlos en una tabla
    public ArrayList<ItemCesta> getItems() {
        return items;
    }
}
