package ar.unlu.poo.Modelo;

public class Casa extends Casillero{
    public Casa(Jugador propietario){
        super(propietario, 0);
    }

    @Override
    public boolean aceptarFichaDe(Jugador jugador) {
        return this.propietario.equals(jugador);
    } //solo acepta fichas de su dueño, saltea la del rival.

    @Override
    public boolean puedeIniciarMovimiento(Jugador jugador) {
        return false;
    } //no se puede elegir una casa para agarrar fichas y repartir
}
