package edu.fiuba.algo3.modelo.terreno;

import edu.fiuba.algo3.modelo.unidad.Unidad;

public interface Terreno {
    boolean esTransitablePorTerrestre();
    boolean esSeguroParaVekTerrestre();
    default boolean esOcupable() {
        return esTransitablePorTerrestre();
    }
    boolean bloqueaDisparoDirecto();
    void aplicarEfecto(Unidad unidad);
    default void aplicarEfectoAlAtravesar(Unidad unidad) {
    }
    Terreno recibirDanio(int danio);
    void aceptar(VisitanteTerreno visitante);
}