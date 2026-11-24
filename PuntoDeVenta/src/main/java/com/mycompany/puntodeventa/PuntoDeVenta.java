/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.puntodeventa;

import java.util.*;

/**
 *
 * @author jorge
 */

/*Clase principal del Punto de Venta: aqui empieza el programa porque tiene el main.
 * Tambien es la "clase de prueba" que pide la tarea.
 *
 * Aqui se guardan las listas con los datos del sistema. Son static para que todas
 * las ventanas usen la misma lista sin tener que pasarsela de una ventana a otra
 * (igual que listaUsuarios en el proyecto InicioSesion).
 * Todo se guarda en memoria, asi que al cerrar el programa se pierde lo que se agrego.
 */
public class PuntoDeVenta {

    //Lista con todos los usuarios que pueden iniciar sesion
    static ArrayList<Usuario> listaUsuarios = new ArrayList<>();

    public static void main(String[] args) {
        /*Este bloque del tema Nimbus lo genera NetBeans en el main de cada JFrame.
         * Lo pase aqui porque el programa empieza en esta clase: si se queda en el main
         * de J_InicioSesion nunca se ejecuta y las ventanas no salen con el tema Nimbus.
         */
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
            System.out.println("No se pudo poner el tema Nimbus, se usa el tema normal");
        }
        //</editor-fold>

        cargarDatosDeEjemplo();

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(() -> new J_InicioSesion().setVisible(true));
    }

    //Usuarios que ya existen al abrir el programa, para poder entrar sin registrarse
    static void cargarDatosDeEjemplo() {
        listaUsuarios.add(new Usuario("admin", "1234", "Administrador"));
    }
}
