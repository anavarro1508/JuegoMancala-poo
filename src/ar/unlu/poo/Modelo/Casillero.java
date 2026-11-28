package ar.unlu.poo.Modelo;

public abstract class Casillero {
    protected int cantidadFichas;
    protected Jugador propietario;

    public Casillero(Jugador propietario, int cantidadFichas){
        this.propietario = propietario;
        this.cantidadFichas = cantidadFichas;
    }

    public int getCantidadFichas(){
        return this.cantidadFichas;
    }
    public Jugador getPropietario(){
        return this.propietario;
    }

    public boolean estaVacio(){
        return cantidadFichas == 0;
    }

    public void agregarFicha(){
        cantidadFichas++;
    }
    public void agregarFichas(int cantidad){
        this.cantidadFichas += cantidad; //cuando la saca recibe fichas capturadas o fin de ronda
    }
    public int vaciar(){
        int fichas_vaciadas = cantidadFichas;
        cantidadFichas = 0;
        return fichas_vaciadas;
    }

    public abstract boolean aceptarFichaDe(Jugador jugador);
    public abstract boolean puedeIniciarMovimiento(Jugador jugador);
}
