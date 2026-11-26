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
 * Tambien es la "clase de prueba" que pide la tarea, por eso aqui esta procesarPago().
 *
 * Aqui se guardan las listas con los datos del sistema. Son static para que todas
 * las ventanas usen la misma lista sin tener que pasarsela de una ventana a otra
 * (igual que listaUsuarios en el proyecto InicioSesion).
 * Todo se guarda en memoria, asi que al cerrar el programa se pierde lo que se agrego.
 */
public class PuntoDeVenta {

    //Todos los usuarios que pueden iniciar sesion. Como la lista es de tipo Usuario,
    //guarda Administradores y Clientes juntos (polimorfismo)
    static ArrayList<Usuario> listaUsuarios = new ArrayList<>();

    //Inventario de la tienda: todos los productos dados de alta
    static ArrayList<Producto> listaProductos = new ArrayList<>();

    //Ventas que ya se pagaron. Se llena en la ventana de pago y con ella se arma el reporte de ventas
    static ArrayList<Venta> listaVentas = new ArrayList<>();

    //Aqui empieza el programa: pone el tema Nimbus, carga los datos de ejemplo y abre el inicio de sesion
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

    /*Procesa cualquier forma de pago (este es el metodo que pide la tarea).
     * El parametro es de tipo Pago, pero lo que llega en realidad es un PagoTarjeta,
     * un PagoPayPal o un PagoEfectivo. Este metodo no sabe cual de los tres es: solo llama
     * a realizarPago() y Java ejecuta la version del hijo que llego (polimorfismo).
     * Regresa true si el pago se aprobo.
     */
    static boolean procesarPago(Pago pago) {
        return pago.realizarPago();
    }

    //Datos que ya existen al abrir el programa, para poder probarlo sin capturar todo
    static void cargarDatosDeEjemplo() {
        //Usuarios: un administrador y un cliente de prueba
        listaUsuarios.add(new Administrador("admin", "1234", "Administrador"));
        listaUsuarios.add(new Cliente("cliente", "1234", "Cliente de prueba"));

        //Productos: codigo, nombre, categoria, precio, existencias y el archivo de su foto (en src/main/resources/imagenes)
        listaProductos.add(new Producto("P01", "Refresco 600 ml", "Bebidas", 18.50, 24, "refresco.png"));
        listaProductos.add(new Producto("P02", "Papas fritas 45 g", "Botanas", 17.00, 30, "papas.png"));
        listaProductos.add(new Producto("P03", "Galletas de chocolate", "Galletas", 15.00, 20, "galletas.png"));
        listaProductos.add(new Producto("P04", "Agua natural 1 L", "Bebidas", 12.00, 40, "agua.png"));
        listaProductos.add(new Producto("P05", "Leche entera 1 L", "Lácteos", 28.50, 15, "leche.png"));
        listaProductos.add(new Producto("P06", "Pan de caja grande", "Panadería", 45.00, 10, "pan.png"));
    }
}
