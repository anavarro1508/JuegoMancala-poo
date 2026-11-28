package ar.unlu.poo.Modelo;

public class Hueco extends Casillero{
    private Hueco huecoOpuesto;

    public Hueco(Jugador propietario, int cantidadFichas){
        super(propietario, cantidadFichas);
    }

    public Hueco getHuecoOpuesto() {
        return this.huecoOpuesto;
    }
    public void setHuecoOpuesto(Hueco huecoOpuesto){
        this.huecoOpuesto = huecoOpuesto;
    }

    @Override
    public boolean aceptarFichaDe(Jugador jugador) {
        return true;
    }

    @Override
    public boolean puedeIniciarMovimiento(Jugador jugador) {
        return this.propietario.equals(jugador) && !estaVacio();
    }//solo se puede elegir si es tuyo y tiene al menos 1 ficha

}
