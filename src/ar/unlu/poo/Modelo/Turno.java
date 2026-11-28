package ar.unlu.poo.Modelo;

public class Turno {
    private Jugador jugadorActual;
    private Jugador jugador1;
    private Jugador jugador2;
    private boolean turnoExtra;

    public Turno(Jugador jugador1, Jugador jugador2){
        this.jugador1 = jugador1;
        this.jugador2 = jugador2;
        this.jugadorActual = jugador1;
        this.turnoExtra = false;
    }

    public void actualizarTurno(ResultadoJugada resultado){
        if(resultado == ResultadoJugada.TURNO_EXTRA){
            this.turnoExtra = true;
        }else{
            //cambio el turno extra y alterno el jugador actual
            this.turnoExtra = false;
            //si jugadorActual es jugador1, pone a jugador2, si no, pone a jugador1
            jugadorActual = jugadorActual.equals(jugador1) ? jugador2 : jugador1;
        }
    }


    //Consultas y validaciones
    public Jugador getJugadorActual(){
        return this.jugadorActual;
    }
    public boolean esTurnoDe(Jugador jugador){
        return this.jugadorActual.equals(jugador);
    }
    public boolean tieneTurnoExtra(){
        return this.turnoExtra;
    }
    public void validarTurnoDe(Jugador jugador){
        if(!esTurnoDe(jugador)){
            throw new IllegalStateException("No es el turno de "+ jugador.getNombre());
        }
    }
}
