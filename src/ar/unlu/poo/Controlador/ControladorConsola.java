package ar.unlu.poo.Controlador;

import ar.unlu.poo.Modelo.JuegoMancala;
import ar.unlu.poo.Modelo.Jugador;
import ar.unlu.poo.Vista.IVista;

import java.util.List;

public class ControladorConsola {
    private JuegoMancala modelo;
    private Jugador jugador;
    private IVista vista;

    public ControladorConsola(JuegoMancala modelo, Jugador jugador){
        this.modelo = modelo;
        this.jugador = jugador;
    }

    public void setVista(IVista vista){
        this.vista = vista;
    }

    public void iniciarPartida(){
        modelo.iniciarNuevaRonda();
    }
    public void jugarHueco(int huecoElegido){
        try{
            modelo.realizarJugada(this.jugador, huecoElegido);
        }catch (IllegalArgumentException | IllegalStateException e){
            vista.mostrarError(e.getMessage());
        }
    }
    public boolean esMiTurno(){
        return modelo.esTurnoDe(this.jugador);
    }
    public String getNombreJugador(){
        return this.jugador.getNombre();
    }
    public String getNombreRival(){
        return modelo.getJugador1().equals(this.jugador) ? modelo.getJugador2().getNombre() : modelo.getJugador1().getNombre();
    }
    public List<Integer> obtenerMisHuecos(){
        return modelo.obtenerFichasHuecosDe(this.jugador);
    }
    public List<Integer> obtenerHuecosRival(){
        return modelo.obtenerFichasHuecosDe(getRival());
    }
    public int obtenerMiCasa(){
        return modelo.obtenerFichasCasaDe(this.jugador);
    }
    public int ObtenerCasaRival(){
        return modelo.obtenerFichasCasaDe(getRival());
    }
    public boolean esRondaFinalizada(){
        return modelo.esRondaFinalizada();
    }
    public String obtenerResultadoFin(){
        if(modelo.getGanadorRonda() == null){
            return "¡EMPATE!";
        }else{
            return "¡Ganó "+ modelo.getGanadorRonda().getNombre().toUpperCase() +"!";
        }
    }

    private Jugador getRival(){
        return modelo.getJugador1().equals(this.jugador) ? modelo.getJugador2() : modelo.getJugador1();
    }
}
