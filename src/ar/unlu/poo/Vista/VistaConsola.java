package ar.unlu.poo.Vista;

import ar.unlu.poo.Controlador.ControladorConsola;
import ar.unlu.poo.Modelo.Evento;
import ar.unlu.poo.Modelo.Jugador;
import ar.unlu.poo.Observer.IObservador;

import java.util.List;
import java.util.Scanner;

public class VistaConsola implements IVista, IObservador {
    private ControladorConsola controlador;
    private Scanner scanner;

    public VistaConsola(ControladorConsola controlador, Scanner scanner){
        this.controlador = controlador;
        this.scanner = scanner;
    }

    public boolean esMiTurno(){
        return controlador.esMiTurno();
    }

    private void dibujarTablero(){
        List<Integer> misHuecos = controlador.obtenerMisHuecos();
        List<Integer> huecosRival = controlador.obtenerHuecosRival();
        int miCasa = controlador.obtenerMiCasa();
        int casaRival = controlador.ObtenerCasaRival();

        System.out.println("\n================ TABLERO DE " + controlador.getNombreJugador().toUpperCase() + " ================");

        // 1. Fila superior: Huecos del rival en orden inverso (índice 5 a 0)
        System.out.print("          ");
        for (int i = huecosRival.size() - 1; i >= 0; i--) {
            System.out.printf("[%2d] ", huecosRival.get(i));
        }
        System.out.println();

        // 2. Fila del medio: Casa del rival a la izquierda y Mi Casa a la derecha
        System.out.printf("Casa %-4s (%2d)                          (%2d) Mi Casa%n",
                controlador.getNombreRival().toUpperCase(), casaRival, miCasa);

        // 3. Fila inferior: Mis huecos en orden normal (índice 0 a 5)
        System.out.print("          ");
        for (int i = 0; i < misHuecos.size(); i++) {
            System.out.printf("[%2d] ", misHuecos.get(i));
        }
        System.out.println();

        // 4. Guía de selección (1 a 6) para el jugador local
        System.out.println("           1    2    3    4    5    6");
        System.out.println("=================================================\n");

    }

    public void pedirJugada(){
        int huecoElegido = -1;
        boolean entradaValida = false;

        while(!entradaValida){
            System.out.println("[" + controlador.getNombreJugador().toUpperCase() + "] Elegí un hueco (1 a 6): ");

            if(scanner.hasNextInt()){
                huecoElegido = scanner.nextInt();
                if(huecoElegido >= 1 && huecoElegido <= 6){
                    entradaValida = true;
                }else {
                    System.out.println("Número fuera de rango. Debe ser entre 1 y 6.");
                }
            }else{
                System.out.println("Entrada invalida. Por favor ingresá un número.");
                scanner.next();// Limpia lo que escribió para no entrar en bucle infinito
            }
        }
        // Traducimos de [1..6] a índice [0..5] para el controlador
        controlador.jugarHueco(huecoElegido - 1);
    }

    @Override
    public void mostrarError(String mensaje){
        System.out.println("[ERROR - " + controlador.getNombreJugador().toUpperCase() + " ]"+ mensaje);
        pedirJugada();
    }

    @Override
    public void actualizar(Evento evento){
        //String jugadorActivo = controlador.esMiTurno() ? controlador.getNombreJugador() : controlador.getNombreRival();
        switch (evento){
            case INICIO_RONDA:
                System.out.println("\n=== [" + controlador.getNombreJugador().toUpperCase() + "] ¡Inició la partida! ===");
                dibujarTablero();
                break;
            case MOVIMIENTO_REALIZADO:
                dibujarTablero();
                break;
            case TURNO_EXTRA:
                String quienJugo = controlador.esMiTurno() ? controlador.getNombreJugador() : controlador.getNombreRival();
                System.out.println("¡"+ quienJugo.toUpperCase() +" tiene un turno extra!");
                dibujarTablero();
                break;
            case CAPTURA_REALIZADA:
                boolean fueQuienTieneTurno = controlador.esRondaFinalizada() ? controlador.esMiTurno() : !controlador.esMiTurno();
                String quienCapturo = fueQuienTieneTurno ? controlador.getNombreJugador() : controlador.getNombreRival();
                System.out.println("¡"+ quienCapturo.toUpperCase() +" realizo una captura!");
                dibujarTablero();
                break;
            case FIN_RONDA:
                System.out.println(controlador.obtenerResultadoFin());
                break;
            default:
                break;
        }
    }

}
