/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.mavenproject1;

import javax.swing.*;

/**
 *
 * @author jorge
 */


public class Mavenproject1 extends JFrame {

    //Constructor: se manda a llamar con new Mavenproject1
    public Mavenproject1() {
        setTitle("Ventana 1");
        setSize(400, 400);
        setLocationRelativeTo(null); //Para que salga en el centro de la pantalla
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        //Barra de menu con el menu Navegar y sus opciones
        JMenuBar barra = new JMenuBar();
        JMenu menu = new JMenu("Navegar");
        JMenuItem irVentana2 = new JMenuItem("Ir a la ventana 2");
        JMenuItem salir = new JMenuItem("Salir");
        menu.add(irVentana2);
        menu.add(salir);
        barra.add(menu);
        setJMenuBar(barra);

        //abre la ventana 2 y cierra esta
        irVentana2.addActionListener(e -> {
            new Ventana2().setVisible(true);
            dispose();
        });

        //cierra el programa
        salir.addActionListener(e -> System.exit(0));

        add(new JLabel("Esta es la ventana 1", SwingConstants.CENTER));
    }

    //Main: abre la ventana 1
    public static void main(String[] args) {
        new Mavenproject1().setVisible(true);
    }
}

//Ventana 2 con un menu para regresar a la ventana 1
class Ventana2 extends JFrame {

    //se manda a llamar con new Ventana2
    public Ventana2() {
        setTitle("Ventana 2 xd");
        setSize(400, 300);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        //Barra de menu con el menu Navegar y sus opciones
        JMenuBar barra = new JMenuBar();
        JMenu menu = new JMenu("Navegar");
        JMenuItem irVentana1 = new JMenuItem("Ir a la ventana 67");
        JMenuItem salir = new JMenuItem("Salir");
        menu.add(irVentana1);
        menu.add(salir);
        barra.add(menu);
        setJMenuBar(barra);

        //abre la ventana 1 y cierra esta
        irVentana1.addActionListener(e -> {
            new Mavenproject1().setVisible(true);
            dispose();
        });

        //cierra el programa
        salir.addActionListener(e -> System.exit(0));

        add(new JLabel("Esta es la ventana 2 xd", SwingConstants.CENTER));
    }
}