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

//Clase hija de Usuario: el administrador maneja el inventario y ve las ventas
public class Administrador extends Usuario {

    //Constructor
    public Administrador(String id, String contraseña, String nombre) {
        //Llama al constructor de Usuario
        super(id, contraseña, nombre);
    }

    //Abre la ventana del administrador
    @Override
    public void abrirMenu() {
        new J_Administrador(this).setVisible(true);
    }
}
