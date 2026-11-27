/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.puntodeventa;

import java.util.*;

/**
 *
 * @author Jorge Martin Gomez
 * @author Oscar Jesus Martin Valencia
 * @author Edgar Froylan Gallegos Ortiz
 * @author Roberto Gonzalez Vazquez
 */

//Cesta de compras del cliente
public class Cesta {

    private ArrayList<ItemCesta> items = new ArrayList<>(); //Renglones de la cesta

    //Agrega un producto a la cesta (regresa false si no se puede)
    public boolean agregarProducto(Producto producto, int cantidad) {
        if (cantidad <= 0) {
            return false;
        }

        //Se busca si ya estaba en la cesta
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

        //Si no estaba, se agrega un renglon nuevo
        if (cantidad > producto.getExistencias()) {
            return false;
        }
        items.add(new ItemCesta(producto, cantidad));
        return true;
    }

    //Quita un renglon de la cesta
    public void quitarProducto(int posicion) {
        items.remove(posicion);
    }

    //Total de la cesta
    public double getTotal() {
        double total = 0;
        for (int i = 0; i < items.size(); i++) {
            total = total + items.get(i).getSubtotal();
        }
        return total;
    }

    //Total de piezas en la cesta
    public int getTotalPiezas() {
        int piezas = 0;
        for (int i = 0; i < items.size(); i++) {
            piezas = piezas + items.get(i).getCantidad();
        }
        return piezas;
    }

    //true si la cesta esta vacia
    public boolean estaVacia() {
        return items.isEmpty();
    }

    //Vacia la cesta sin comprar
    public void vaciar() {
        items.clear();
    }

    //Al pagar: descuenta del inventario y vacia la cesta
    public void confirmarCompra() {
        for (int i = 0; i < items.size(); i++) {
            ItemCesta contenedor = items.get(i);
            contenedor.getProducto().descontarExistencias(contenedor.getCantidad());
        }
        vaciar();
    }

    //Regresa los renglones de la cesta
    public ArrayList<ItemCesta> getItems() {
        return items;
    }
}
