/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.puntodeventa;

/**
 *
 * @author jorge
 */

//Esta clase hereda de Usuario, o sea que ya trae el id, la contraseña, el nombre y los getters.
//El administrador es el que da de alta productos, consulta el inventario, ve el reporte de ventas
//y administra los usuarios.
public class Administrador extends Usuario {

    //Constructor: se manda a llamar con new Administrador("admin", "1234", "Administrador")
    public Administrador(String id, String contraseña, String nombre) {
        //super manda los datos al constructor de la clase Usuario
        super(id, contraseña, nombre);
    }

    //Se SOBRESCRIBE el metodo abstracto del padre con la version del administrador:
    //abre la ventana del administrador. this es este mismo objeto; se le pasa a la ventana
    //para que muestre el nombre de quien entro
    @Override
    public void abrirMenu() {
        new J_Administrador(this).setVisible(true);
    }

    //Nombre de este tipo de usuario; sale en la tabla de la ventana de usuarios
    @Override
    public String getTipo() {
        return "Administrador";
    }
}
