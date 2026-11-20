/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.iniciosesion;

import java.util.*;

/**
 *
 * @author jorge
 */


public class InicioSesion {
    
    static ArrayList <Usuario> listaUsuarios=new ArrayList <> ();
    public static void main(String[] args){
        new J_InicioSesion().setVisible(true);
    }
    
     String id, contraseña, nombre;

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getContraseña() {
        return contraseña;
    }

    public void setContraseña(String contraseña) {
        this.contraseña = contraseña;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public InicioSesion() {
    }

    public InicioSesion(String id, String contraseña, String nombre) {
        this.id = id;
        this.contraseña = contraseña;
        this.nombre = nombre;
    }

   
}
