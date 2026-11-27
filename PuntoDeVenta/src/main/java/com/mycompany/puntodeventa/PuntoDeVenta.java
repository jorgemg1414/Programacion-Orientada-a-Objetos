/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.puntodeventa;

import java.util.*;

/**
 *
 * @author Jorge Martin Gomez
 * @author Oscar Jesus Martin Valencia
 * @author Edgar Froylan Gallegos Ortiz
 * @author Roberto Gonzalez Vazquez
 */

//Clase principal: tiene el main y las listas con los datos del programa
public class PuntoDeVenta {

    //Usuarios (administradores y clientes juntos)
    static ArrayList<Usuario> listaUsuarios = new ArrayList<>();

    //Productos de la tienda
    static ArrayList<Producto> listaProductos = new ArrayList<>();

    //Ventas ya pagadas
    static ArrayList<Venta> listaVentas = new ArrayList<>();

    //Aqui empieza el programa
    public static void main(String[] args) {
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

    //Procesa cualquier forma de pago (polimorfismo)
    static boolean procesarPago(Pago pago) {
        return pago.realizarPago();
    }

    //Datos de ejemplo para probar el programa
    static void cargarDatosDeEjemplo() {
        //Usuarios de prueba
        listaUsuarios.add(new Administrador("admin", "1234", "Administrador"));
        listaUsuarios.add(new Cliente("cliente", "1234", "Cliente de prueba"));

        //Productos: codigo, nombre, categoria, precio, existencias y foto
        listaProductos.add(new Producto("P01", "Refresco 600 ml", "Bebidas", 18.50, 24, "refresco.png"));
        listaProductos.add(new Producto("P02", "Papas fritas 45 g", "Botanas", 17.00, 30, "papas.png"));
        listaProductos.add(new Producto("P03", "Galletas de chocolate", "Galletas", 15.00, 20, "galletas.png"));
        listaProductos.add(new Producto("P04", "Agua natural 1 L", "Bebidas", 12.00, 40, "agua.png"));
        listaProductos.add(new Producto("P05", "Leche entera 1 L", "Lácteos", 28.50, 15, "leche.png"));
        listaProductos.add(new Producto("P06", "Pan de caja grande", "Panadería", 45.00, 10, "pan.png"));
    }
}
