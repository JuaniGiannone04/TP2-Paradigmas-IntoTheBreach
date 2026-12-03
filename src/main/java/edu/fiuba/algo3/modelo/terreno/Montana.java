package edu.fiuba.algo3.modelo.terreno;

import edu.fiuba.algo3.modelo.unidad.Unidad;

public class Montana implements Terreno {
    @Override
    public boolean esTransitablePorTerrestre() {
        return false;
    }

    @Override
    public boolean esSeguroParaVekTerrestre() {
        return false;
    }

    @Override
    public boolean bloqueaDisparoDirecto() {
        return true;
    }

    @Override
    public void aplicarEfecto(Unidad unidad) {
        // Las unidades voladoras pueden pasar por encima, no les aplica efecto
    }

    @Override
    public Terreno recibirDanio(int danio) {
        return this; // Es indestructible
    }
    @Override
    public void aceptar(VisitanteTerreno visitante) {
        visitante.visitarMontana();
    }
}