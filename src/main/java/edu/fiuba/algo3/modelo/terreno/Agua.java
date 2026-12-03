package edu.fiuba.algo3.modelo.terreno;

import edu.fiuba.algo3.modelo.unidad.Unidad;

public class Agua implements Terreno {
    @Override
    public boolean esTransitablePorTerrestre() {
        return true;
    }

    @Override
    public boolean esSeguroParaVekTerrestre() {
        return false;
    }

    @Override
    public boolean bloqueaDisparoDirecto() {
        return false;
    }

    @Override
    public void aplicarEfecto(Unidad unidad) {
        unidad.aplicarEfectoAgua();
    }

    @Override
    public Terreno recibirDanio(int danio) {
        return this;
    }
    @Override
    public void aceptar(VisitanteTerreno visitante) {
        visitante.visitarAgua();
    }
}