/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.puntodeventa;

/**
 *
 * @author jorge
 */

//Esta clase hereda de Usuario y ademas tiene su propia cesta de compras.
//El cliente es el que agrega productos a la cesta y paga.
//Todos los que se registran en la ventana Registro son clientes.
public class Cliente extends Usuario {

    private Cesta cesta; //Cesta de compras de este cliente (cada cliente tiene la suya)

    //Constructor: se manda a llamar con new Cliente("cliente", "1234", "Cliente de prueba")
    public Cliente(String id, String contraseña, String nombre) {
        //super manda los datos al constructor de la clase Usuario
        super(id, contraseña, nombre);
        this.cesta = new Cesta(); //La cesta empieza vacia
    }

    //Se SOBRESCRIBE el metodo abstracto del padre con la version del cliente:
    //abre la tienda y le pasa este mismo objeto (this) para que trabaje con su cesta
    @Override
    public void abrirMenu() {
        new J_Tienda(this).setVisible(true);
    }

    //Nombre de este tipo de usuario; sale en la tabla de la ventana de usuarios
    @Override
    public String getTipo() {
        return "Cliente";
    }

    //Regresa la cesta de este cliente; la tienda y la ventana de pago trabajan con ella
    public Cesta getCesta() {
        return cesta;
    }
}
