package ar.unlu.poo.Modelo;

import java.util.ArrayList;
import java.util.List;

public class Tablero {
    public static final int HUECOS_POR_JUGADOR = 6;
    public static final int FICHAS_INICIALES = 4;

    private List<Casillero> casilleros;
    private Jugador jugador1;
    private Jugador jugador2;

    public Tablero(Jugador j1, Jugador j2){
        this.jugador1 = j1;
        this.jugador2 = j2;
        this.casilleros = new ArrayList<>();

        inicializarCasilleros();
        enlazarOpuestos();
    }

    private void inicializarCasilleros(){
        //Huecos del 0 al 5 para Jugador1
        for(int i = 0; i<HUECOS_POR_JUGADOR; i++){
            casilleros.add(new Hueco(jugador1, FICHAS_INICIALES));
        }
        //Casa del Jugador1 (casillero 6)
        Casa casaJ1 = new Casa(jugador1);
        casilleros.add(casaJ1);
        jugador1.setCasa(casaJ1);

        //Huecos del 7 al 12, para Jugador2
        for(int i=0; i<HUECOS_POR_JUGADOR; i++){
            casilleros.add(new Hueco(jugador2,FICHAS_INICIALES));
        }
        //Casa del Jugador2 (casillero 13)
        Casa casaJ2 = new Casa(jugador2);
        casilleros.add(casaJ2);
        jugador2.setCasa(casaJ2);
    }

    //Enlazamos los huecos con sus opuestos para la captura
    private void enlazarOpuestos(){
        for(int i=0 ; i < HUECOS_POR_JUGADOR; i++){
            Hueco huecoJ1 = (Hueco) casilleros.get(i);
            Hueco huecoJ2 = (Hueco) casilleros.get(12-i);
            //Recorremos con ambos índices y seteamos los opuestos

            huecoJ1.setHuecoOpuesto(huecoJ2);
            huecoJ2.setHuecoOpuesto(huecoJ1);
        }
    }

    private int obtenerIndiceReal(Jugador jugador, int huecoElegido){
        if(huecoElegido<0 || huecoElegido >= HUECOS_POR_JUGADOR){
            throw new IllegalArgumentException("El hueco debe estar entre 1 y " + (HUECOS_POR_JUGADOR));
        }
        if(jugador.equals(jugador1)){
            return huecoElegido;
        }else{
            return huecoElegido + HUECOS_POR_JUGADOR + 1;
        }
    }

    public ResultadoJugada ejecutarMovimiento(Jugador jugador, int huecoElegido){
        if(huecoElegido<0 || huecoElegido >= HUECOS_POR_JUGADOR){
            throw new IllegalArgumentException("El hueco debe estar entre 1 y " + (HUECOS_POR_JUGADOR));
        }
        if(jugador.equals(jugador2)){
            huecoElegido += HUECOS_POR_JUGADOR + 1;
        }
        Casillero origen = casilleros.get(huecoElegido);
        if(!origen.puedeIniciarMovimiento(jugador)){
            throw new IllegalArgumentException("El casillero no puede iniciar un movimiento!");
        }

        int fichasEnMano = origen.vaciar();
        while(fichasEnMano > 0){
            huecoElegido = (huecoElegido+1) % casilleros.size();
            Casillero destino = casilleros.get(huecoElegido);
            if(destino.aceptarFichaDe(jugador)){
                destino.agregarFicha();
                fichasEnMano--;
            }
        }
        Casillero ultimoCasillero = casilleros.get(huecoElegido);

        // Caso A: cayó en la casa propia
        if(ultimoCasillero.equals(jugador.getCasa())){
            return ResultadoJugada.TURNO_EXTRA;
        }
        // Caso B: cayó en un hueco propio vacío (ahora tiene 1 ficha) y el opuesto tiene fichas
        if(ultimoCasillero instanceof Hueco){
            Hueco ultimoHueco = (Hueco) ultimoCasillero;
            Hueco opuesto = ultimoHueco.getHuecoOpuesto();

            if(ultimoHueco.getPropietario().equals(jugador)
               && ultimoHueco.getCantidadFichas() == 1
                &&  !opuesto.estaVacio()){
                int capturadas = ultimoHueco.vaciar() + opuesto.vaciar();
                jugador.getCasa().agregarFichas(capturadas);
                return ResultadoJugada.CAPTURA;
            }
        }

        //CASO C: Movimiento normal
        return ResultadoJugada.NORMAL;

    }

    //verifico si alguna fila se quedo sin fichas
    public boolean tieneFilaVacia(Jugador jugador){
        int inicio = jugador.equals(jugador1) ? 0 : HUECOS_POR_JUGADOR + 1; //Operador ternario, condicion ? valorSiVerdadero : valorSiFalso

        for(int i = inicio; i < inicio+HUECOS_POR_JUGADOR; i++){ // si es jugador1 recorre del 0 al 5, si es jugador2 del 7 al 12
            //si algún hueco tiene al menos una ficha(entonces la fila no esta vacía)
            if(!casilleros.get(i).estaVacio()){
                //entra al if y retorna falso
                return false;
            }
        }
        //si recorrió los casillero si no salto en el if (la fila esta vacia) retorno true
        return true;
    }

    public boolean hayAlgunJugadorSinFichas(){
        return tieneFilaVacia(jugador1) || tieneFilaVacia(jugador2);
    }

    public void recolectarFichasRestantes(){
        //Si hay un jugador con la fila vacia, recolecto todas las restantes del otro
        for(Casillero casillero: casilleros){
            //si el objeto de casillero es un hueco (puede ser una casa, no se puede recolectar de la casa) y NO está vacío
            if(casillero instanceof Hueco && !casillero.estaVacio()){
                int fichasSobrantes = casillero.vaciar(); //recolecto las fichas
                casillero.getPropietario().getCasa().agregarFichas(fichasSobrantes);
                //las guardo en la casa directamente
            }
        }
    }

    public List<Integer> obtenerFichasHuecosDe(Jugador jugador){
        List<Integer> cantidades = new ArrayList<>();
        int inicio = jugador.equals(jugador1) ? 0 : HUECOS_POR_JUGADOR + 1;

        for(int i = inicio; i < inicio + HUECOS_POR_JUGADOR; i++){
            cantidades.add(casilleros.get(i).getCantidadFichas());
        }
        return cantidades;
    }

    public int obtenerFichasCasaDe(Jugador jugador){
        return jugador.obtenerPuntaje();
    }

}
