package edu.fiuba.algo3.modelo.arma;

import edu.fiuba.algo3.modelo.ubicacion.Casilla;
import edu.fiuba.algo3.modelo.ubicacion.Celda;
import edu.fiuba.algo3.modelo.ubicacion.Direccion;

public interface Arma {
    void atacar(Celda origen, Celda destino);

    boolean esObjetivoValido(Casilla origen, Casilla destino);
}