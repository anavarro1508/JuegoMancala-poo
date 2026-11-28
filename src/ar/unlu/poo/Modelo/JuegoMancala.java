package ar.unlu.poo.Modelo;

import ar.unlu.poo.Observer.IObservable;
import ar.unlu.poo.Observer.IObservador;

import java.util.ArrayList;
import java.util.List;

public class JuegoMancala implements IObservable {
    private Jugador jugador1;
    private Jugador jugador2;
    private Ronda rondaActual;
    private List<Ronda> historialRondas;
    private List<IObservador> observadores;

    public JuegoMancala(Jugador jugador1, Jugador jugador2){
        this.jugador1 = jugador1;
        this.jugador2 = jugador2;

        this.historialRondas = new ArrayList<>();
        this.observadores = new ArrayList<>();
        this.rondaActual = null;
    }

    public void iniciarNuevaRonda(){
        this.rondaActual = new Ronda(jugador1, jugador2);
        this.historialRondas.add(rondaActual);
        notificarObservadores(Evento.INICIO_RONDA);
    }

    public void realizarJugada(Jugador jugador, int huecoElegido){
        if(rondaActual == null){
            throw new IllegalStateException("No hay una ronda iniciada.");
        }
        ResultadoJugada resultado = rondaActual.jugar(jugador, huecoElegido);

        if(resultado == ResultadoJugada.TURNO_EXTRA){
            notificarObservadores(Evento.TURNO_EXTRA);
        }else if(resultado == ResultadoJugada.CAPTURA){
            notificarObservadores(Evento.CAPTURA_REALIZADA);
        }else{
            notificarObservadores(Evento.MOVIMIENTO_REALIZADO);
        }

        if(rondaActual.isFinalizada()){
            notificarObservadores(Evento.FIN_RONDA);
        }else if(resultado != ResultadoJugada.TURNO_EXTRA){
            notificarObservadores(Evento.CAMBIO_TURNO);
        }
    }

    //Consultas
    public Jugador getJugadorActual(){
        return rondaActual.getJugadorActual();
    }
    public boolean esTurnoDe(Jugador jugador){
        return this.rondaActual.esTurnoDe(jugador);
    }
    public boolean esRondaFinalizada(){
        return this.rondaActual.isFinalizada();
    }
    public Jugador getGanadorRonda(){
        return this.rondaActual.getGanador();
    }
    public List<Integer> obtenerFichasHuecosDe(Jugador jugador){
        return this.rondaActual.obtenerFichasHuecosDe(jugador);
    }
    public int obtenerFichasCasaDe(Jugador jugador){
        return this.rondaActual.obtenerFichasCasaDe(jugador);
    }
    public Jugador getJugador1(){
        return this.jugador1;
    }
    public Jugador getJugador2(){
        return this.jugador2;
    }

    //IMPLEMENTACIONES
    @Override
    public void agregarObservador(IObservador observador) {
        if(!observadores.contains(observador)){
            observadores.add(observador);
        }
    }
    @Override
    public void quitarObservador(IObservador observador) {
        observadores.remove(observador);
    }
    @Override
    public void notificarObservadores(Evento evento) {
        for(IObservador o: observadores){
            o.actualizar(evento);
        }
    }
}
