package ar.unlu.poo.Modelo;

public class Jugador {
    private String nombre;
    private Casa casa; //referencia directa a su casa para consultar su puntaje o depositar fichas capturadas

    public Jugador(String nombre){
        this.nombre = nombre;
    }

    public int obtenerPuntaje(){
        return this.casa.cantidadFichas; //la cantidad de fichas que capturo
    }


    public String getNombre(){
        return this.nombre;
    }
    public Casa getCasa(){
        return this.casa;
    }
    public void setCasa(Casa casa){
        this.casa = casa;
    }
}
