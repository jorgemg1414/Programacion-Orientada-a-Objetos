/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.puntodeventa;

/**
 *
 * @author jorge
 */

/*Clase BASE (o padre) de todas las personas que pueden iniciar sesion.
 * Es abstracta: no se puede hacer new Usuario(...), solo new Administrador(...)
 * o new Cliente(...). Los dos tipos se guardan juntos en PuntoDeVenta.listaUsuarios.
 */
public abstract class Usuario {

    //private: solo esta clase los puede cambiar; las demas (incluidas las hijas) los leen con los getters
    private String id;         //Usuario con el que se inicia sesion, ej. "admin"
    private String contraseña; //Contraseña para entrar
    private String nombre;     //Nombre de la persona, se usa para saludarla

    //Constructor: las clases hijas lo mandan a llamar con super(id, contraseña, nombre)
    public Usuario(String id, String contraseña, String nombre) {
        this.id = id;
        this.contraseña = contraseña;
        this.nombre = nombre;
    }

    /*Metodo abstracto: aqui solo se declara, sin cuerpo.
     * Cada clase hija esta OBLIGADA a escribir su propia version con @Override:
     * el Administrador abre su ventana y el Cliente abre la tienda.
     * Asi el inicio de sesion solo llama usuario.abrirMenu() sin preguntar de que tipo es (polimorfismo).
     */
    public abstract void abrirMenu();

    /*Otro metodo abstracto: cada tipo de usuario regresa su nombre ("Administrador" o "Cliente").
     * Se usa en la tabla de la ventana de usuarios. Es igual que getTipo() de Cuarto y de Cliente
     * en el Hotel Nodora.
     */
    public abstract String getTipo();

    /*Getters: regresan el valor de los atributos (son private, por eso se necesitan)*/
    //Regresa el usuario con el que se inicia sesion
    public String getId() {
        return id;
    }

    //Regresa la contraseña; el inicio de sesion la usa para compararla con la que se escribio
    public String getContraseña() {
        return contraseña;
    }

    //Regresa el nombre de la persona
    public String getNombre() {
        return nombre;
    }
}
