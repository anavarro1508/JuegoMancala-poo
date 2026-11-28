package ar.unlu.poo.Modelo;

import java.util.List;

public class Ronda {
    private Tablero tablero;
    private Turno turno;
    private Jugador jugador1;
    private Jugador jugador2;
    private Jugador ganador; //empieza en null
    private boolean finalizada;

    public Ronda(Jugador jugador1, Jugador jugador2){
        this.jugador1 = jugador1;
        this.jugador2 = jugador2;
        this.tablero = new Tablero(jugador1, jugador2);
        this.turno = new Turno(jugador1, jugador2);
        this.ganador = null;
        this.finalizada = false;
    }

    public ResultadoJugada jugar(Jugador jugador, int huecoElegido){
        if(finalizada == true){
            throw new IllegalStateException("La ronda ya finalizó");
        }

        if(!turno.esTurnoDe(jugador)){
            throw new IllegalArgumentException("No es el turno de "+ jugador.getNombre());
        }
        ResultadoJugada resultado = tablero.ejecutarMovimiento(jugador, huecoElegido);
        if(tablero.hayAlgunJugadorSinFichas()){
            finalizarRonda();
        }
        turno.actualizarTurno(resultado);
        return resultado;
    }

    private void finalizarRonda(){
        tablero.recolectarFichasRestantes();
        this.finalizada = true;
        if (jugador1.obtenerPuntaje() > jugador2.obtenerPuntaje()){
            this.ganador = jugador1;
        } else if (jugador2.obtenerPuntaje() > jugador1.obtenerPuntaje()){
            this.ganador = jugador2;
        } else{
            this.ganador = null; //empate
        }
    }

    public boolean isFinalizada(){
        return this.finalizada;
    }
    public Jugador getGanador(){
        return this.ganador;
    }
    public Jugador getJugadorActual(){
        return this.turno.getJugadorActual();
    }
    public boolean esTurnoDe(Jugador jugador){
        return this.turno.esTurnoDe(jugador);
    }
    public List<Integer> obtenerFichasHuecosDe(Jugador jugador){
        return this.tablero.obtenerFichasHuecosDe(jugador);
    }
    public int obtenerFichasCasaDe(Jugador jugador){
        return this.tablero.obtenerFichasCasaDe(jugador);
    }
}
