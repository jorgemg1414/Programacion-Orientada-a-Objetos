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

//Clase padre (abstracta) de los usuarios: Administrador y Cliente heredan de ella
public abstract class Usuario {

    private String id;         //Usuario para iniciar sesion
    private String contraseña; //Contraseña para entrar
    private String nombre;     //Nombre de la persona

    //Constructor
    public Usuario(String id, String contraseña, String nombre) {
        this.id = id;
        this.contraseña = contraseña;
        this.nombre = nombre;
    }

    //Metodo abstracto: cada hija abre su propia ventana
    public abstract void abrirMenu();

    //Getters
    public String getId() {
        return id;
    }

    public String getContraseña() {
        return contraseña;
    }

    public String getNombre() {
        return nombre;
    }
}
