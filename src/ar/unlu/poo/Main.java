package ar.unlu.poo;

import ar.unlu.poo.Controlador.ControladorConsola;
import ar.unlu.poo.Modelo.JuegoMancala;
import ar.unlu.poo.Modelo.Jugador;
import ar.unlu.poo.Vista.VistaConsola;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // 1. Pedimos los nombres por teclado
        System.out.print("Ingresá el nombre del Jugador 1: ");
        String nombre1 = scanner.nextLine().trim();
        while (nombre1.isEmpty()) {
            System.out.print("El nombre no puede estar vacío. Ingresá el nombre del Jugador 1: ");
            nombre1 = scanner.nextLine().trim();
        }

        System.out.print("Ingresá el nombre del Jugador 2: ");
        String nombre2 = scanner.nextLine().trim();
        while (nombre2.isEmpty() || nombre2.equalsIgnoreCase(nombre1)) {
            System.out.print("Nombre vacío o repetido. Ingresá otro nombre para el Jugador 2: ");
            nombre2 = scanner.nextLine().trim();
        }

        Jugador j1 = new Jugador(nombre1);
        Jugador j2 = new Jugador(nombre2);
        JuegoMancala juego = new JuegoMancala(j1, j2);

        ControladorConsola controlador1 = new ControladorConsola(juego, j1);
        ControladorConsola controlador2 = new ControladorConsola(juego, j2);

        VistaConsola vista1 = new VistaConsola(controlador1, scanner);
        VistaConsola vista2 = new VistaConsola(controlador2, scanner);

        controlador1.setVista(vista1);
        controlador2.setVista(vista2);
        juego.agregarObservador(vista1);
        juego.agregarObservador(vista2);

        controlador1.iniciarPartida();

        while(!juego.esRondaFinalizada()){
            if(vista1.esMiTurno()){
                vista1.pedirJugada();
            }else{
                vista2.pedirJugada();
            }
        }
        scanner.close();
    }
}
