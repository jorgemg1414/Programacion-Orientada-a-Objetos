/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.puntodeventa;

/**
 *
 * @author jorge
 */

//Representa a una persona que puede iniciar sesion en el Punto de Venta.
//Los objetos se guardan en PuntoDeVenta.listaUsuarios.
public class Usuario {

    //private: solo esta clase los puede cambiar, las demas los leen con los getters
    private String id;         //Usuario con el que se inicia sesion, ej. "admin"
    private String contraseña; //Contraseña para entrar
    private String nombre;     //Nombre de la persona, se usa para saludarla

    //Constructor: se manda a llamar con new Usuario("admin", "1234", "Administrador")
    public Usuario(String id, String contraseña, String nombre) {
        this.id = id;
        this.contraseña = contraseña;
        this.nombre = nombre;
    }

    /*Getters*/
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
