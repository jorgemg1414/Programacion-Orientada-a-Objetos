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

    //Se SOBRESCRIBE el metodo abstracto del padre con la version del cliente
    @Override
    public void abrirMenu() {
        //Por ahora solo avisa que entro como cliente y regresa al inicio de sesion;
        //cuando exista la ventana J_Tienda, aqui se va a abrir
        JOptionPane.showMessageDialog(null, "Bienvenido " + getNombre() + "\nEntraste como cliente");
        new J_InicioSesion().setVisible(true);
    }

    public Cesta getCesta() {
        return cesta;
    }
}
