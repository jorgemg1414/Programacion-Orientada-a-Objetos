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

//Clase hija de Usuario: el cliente compra y tiene su propia cesta
public class Cliente extends Usuario {

    private Cesta cesta; //Cesta de compras del cliente

    //Constructor
    public Cliente(String id, String contraseña, String nombre) {
        //Llama al constructor de Usuario
        super(id, contraseña, nombre);
        this.cesta = new Cesta(); //La cesta empieza vacia
    }

    //Abre la tienda
    @Override
    public void abrirMenu() {
        new J_Tienda(this).setVisible(true);
    }

    //Regresa la cesta del cliente
    public Cesta getCesta() {
        return cesta;
    }
}
