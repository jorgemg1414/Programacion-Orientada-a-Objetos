import javax.swing.*;
import java.awt.event.*;

/**
 *
 * @author jorge
 */

//Bina: Martin Gomez Jorge, Martin Valencia Oscar Jesus

//Juego de 3 en linea para 2 jugadores.
//La ventana se hizo con la paleta del GUI Designer (archivo TresEnLinea.form)
//y aqui solo va lo que hace cada boton.
public class TresEnLinea extends JFrame {

    //Componentes que se pusieron con la paleta.
    //No llevan new porque IntelliJ los crea a partir del archivo .form
    private JPanel panelPrincipal;
    private JTextField txtJugador1;
    private JTextField txtJugador2;
    private JButton btnIniciar;
    private JButton btnNuevoJuego;
    private JLabel lblTurno;
    private JButton btn1;
    private JButton btn2;
    private JButton btn3;
    private JButton btn4;
    private JButton btn5;
    private JButton btn6;
    private JButton btn7;
    private JButton btn8;
    private JButton btn9;
    private JLabel lblNombreX;
    private JLabel lblPuntosX;
    private JLabel lblNombreO;
    private JLabel lblPuntosO;
    private JLabel lblEmpates;
    private JLabel lblPartidas;

    //Arreglo con las 9 casillas para recorrerlas con un for
    private JButton casillas[];

    //Datos del juego
    private String nombreX;
    private String nombreO;
    private String turno = "X";
    private int movimientos = 0;
    private int puntosX = 0;
    private int puntosO = 0;
    private int empates = 0;
    private boolean juegoIniciado = false;

    public TresEnLinea() {
        super("Tres en línea");
        setContentPane(panelPrincipal);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        //Las casillas van en orden:
        // 1 | 2 | 3
        // 4 | 5 | 6
        // 7 | 8 | 9
        casillas = new JButton[]{btn1, btn2, btn3, btn4, btn5, btn6, btn7, btn8, btn9};

        //A las 9 casillas se les pone la misma accion: tirar en esa casilla
        for (int i = 0; i < 9; i++) {
            JButton casilla = casillas[i];
            casilla.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    jugar(casilla);
                }
            });
        }

        //Boton para capturar los nombres y empezar
        btnIniciar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                iniciarJuego();
            }
        });

        //Boton para borrar el marcador y jugar con otros nombres
        btnNuevoJuego.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                nuevoJuego();
            }
        });

        pack();//Deja la ventana del tamaño del diseño
        setLocation(50,100);
        setVisible(true);
    }

    //Valida los nombres y empieza el juego
    private void iniciarJuego() {
        //trim() quita los espacios para que "   " cuente como vacio
        String nombre1 = txtJugador1.getText().trim();
        String nombre2 = txtJugador2.getText().trim();

        if (nombre1.isEmpty() || nombre2.isEmpty()) {
            JOptionPane.showMessageDialog(null, "Escribe el nombre de los dos jugadores");
        } else if (nombre1.equalsIgnoreCase(nombre2)) {
            JOptionPane.showMessageDialog(null, "Los dos jugadores no pueden tener el mismo nombre");
        } else {
            nombreX = nombre1;
            nombreO = nombre2;
            lblNombreX.setText(nombreX + " (X):");
            lblNombreO.setText(nombreO + " (O):");

            //Mientras se juega no se pueden cambiar los nombres
            txtJugador1.setEditable(false);
            txtJugador2.setEditable(false);
            btnIniciar.setEnabled(false);
            btnNuevoJuego.setEnabled(true);

            juegoIniciado = true;
            reiniciarTablero();
            pack();//Por si el nombre es largo y la ventana tiene que crecer
        }
    }

    //Se ejecuta cada vez que se presiona una casilla
    private void jugar(JButton casilla) {
        //No se puede tirar si todavia no se capturan los nombres
        if (!juegoIniciado) {
            JOptionPane.showMessageDialog(null, "Primero escribe los nombres y presiona Iniciar juego");
            return;
        }

        //No se puede tirar en una casilla ocupada
        if (!casilla.getText().isEmpty()) {
            JOptionPane.showMessageDialog(null, "Esa casilla ya está ocupada, elige otra");
            return;
        }

        //Se pone la X o la O
        casilla.setText(turno);
        movimientos++;

        if (hayGanador()) {
            //El que acaba de tirar es el que gano
            if (turno.equals("X")) {
                puntosX++;
            } else {
                puntosO++;
            }
            terminarPartida("Ganó " + nombreDelTurno() + " (" + turno + ") y se lleva 1 punto");
        } else if (movimientos == 9) {
            //Se llenaron las 9 casillas y nadie gano
            empates++;
            terminarPartida("Empate, nadie completó una línea");
        } else {
            //Nadie ha ganado, le toca al otro jugador
            if (turno.equals("X")) {
                turno = "O";
            } else {
                turno = "X";
            }
            lblTurno.setText("Turno de " + nombreDelTurno() + " (" + turno + ")");
        }
    }

    //Revisa las 8 formas de ganar con el simbolo del que acaba de tirar
    private boolean hayGanador() {
        return hayLinea(btn1, btn2, btn3)    //fila de arriba
            || hayLinea(btn4, btn5, btn6)    //fila de en medio
            || hayLinea(btn7, btn8, btn9)    //fila de abajo
            || hayLinea(btn1, btn4, btn7)    //columna izquierda
            || hayLinea(btn2, btn5, btn8)    //columna de en medio
            || hayLinea(btn3, btn6, btn9)    //columna derecha
            || hayLinea(btn1, btn5, btn9)    //diagonal \
            || hayLinea(btn3, btn5, btn7);   //diagonal /
    }

    //Regresa true si las 3 casillas tienen el simbolo del turno
    private boolean hayLinea(JButton a, JButton b, JButton c) {
        return a.getText().equals(turno) && b.getText().equals(turno) && c.getText().equals(turno);
    }

    //Avisa quien gano, actualiza el marcador y reinicia el tablero
    private void terminarPartida(String resultado) {
        actualizarMarcador();
        JOptionPane.showMessageDialog(null, resultado);
        reiniciarTablero();
    }

    //Deja las 9 casillas vacias y empieza la X
    private void reiniciarTablero() {
        for (int i = 0; i < 9; i++) {
            casillas[i].setText("");
        }
        movimientos = 0;
        turno = "X";
        lblTurno.setText("Turno de " + nombreDelTurno() + " (" + turno + ")");
    }

    //Borra el marcador y deja escribir otros nombres
    private void nuevoJuego() {
        puntosX = 0;
        puntosO = 0;
        empates = 0;
        actualizarMarcador();
        reiniciarTablero();
        juegoIniciado = false;

        txtJugador1.setEditable(true);
        txtJugador2.setEditable(true);
        btnIniciar.setEnabled(true);
        btnNuevoJuego.setEnabled(false);
        lblNombreX.setText("Jugador 1 (X):");
        lblNombreO.setText("Jugador 2 (O):");
        lblTurno.setText("Escribe los nombres y presiona Iniciar juego");
    }

    //Pasa los puntos a los labels del marcador
    private void actualizarMarcador() {
        lblPuntosX.setText("" + puntosX);
        lblPuntosO.setText("" + puntosO);
        lblEmpates.setText("" + empates);
        //Las partidas jugadas son las que gano X, las que gano O y los empates
        lblPartidas.setText("" + (puntosX + puntosO + empates));
    }

    //Regresa el nombre del jugador al que le toca
    private String nombreDelTurno() {
        if (turno.equals("X")) {
            return nombreX;
        } else {
            return nombreO;
        }
    }

    public static void main(String[] args) {
        new TresEnLinea();
    }
}
