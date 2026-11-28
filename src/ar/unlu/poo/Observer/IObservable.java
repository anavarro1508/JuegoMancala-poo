package ar.unlu.poo.Observer;

import ar.unlu.poo.Modelo.Evento;

public interface IObservable {
    void agregarObservador(IObservador observador);
    void quitarObservador(IObservador observador);
    void notificarObservadores(Evento evento);
}
