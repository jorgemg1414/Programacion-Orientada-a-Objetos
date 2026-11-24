/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.puntodeventa;

import javax.swing.JOptionPane;

/**
 *
 * @author jorge
 */

//Esta clase hereda de Usuario, o sea que ya trae el id, la contraseña, el nombre y los getters.
//El administrador es el que da de alta productos y consulta el inventario.
public class Administrador extends Usuario {

    //Constructor: se manda a llamar con new Administrador("admin", "1234", "Administrador")
    public Administrador(String id, String contraseña, String nombre) {
        //super manda los datos al constructor de la clase Usuario
        super(id, contraseña, nombre);
    }

    //Se SOBRESCRIBE el metodo abstracto del padre con la version del administrador
    @Override
    public void abrirMenu() {
        //Por ahora solo avisa que entro como administrador; cuando exista la ventana
        //J_Administrador, aqui se va a abrir
        JOptionPane.showMessageDialog(null, "Bienvenido " + getNombre() + "\nEntraste como administrador");
    }
}
