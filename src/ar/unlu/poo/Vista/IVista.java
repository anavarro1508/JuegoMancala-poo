package ar.unlu.poo.Vista;

import ar.unlu.poo.Observer.IObservador;

public interface IVista extends IObservador {
    void mostrarError(String mensaje);
}
