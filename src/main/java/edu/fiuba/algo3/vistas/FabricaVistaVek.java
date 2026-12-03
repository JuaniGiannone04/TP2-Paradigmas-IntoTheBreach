package edu.fiuba.algo3.vistas;

import edu.fiuba.algo3.modelo.unidad.Avispon;
import edu.fiuba.algo3.modelo.unidad.Luciernaga;
import edu.fiuba.algo3.modelo.unidad.Saltador;
import edu.fiuba.algo3.modelo.unidad.Vek;
import edu.fiuba.algo3.modelo.unidad.VisitanteVek;

public class FabricaVistaVek implements VisitanteVek {

    private VistaVek vistaCreada;

    public VistaVek crear(Vek vek) {
        this.vistaCreada = null;
        vek.aceptar(this);
        return this.vistaCreada;
    }

    @Override
    public void visitarSaltador(Saltador saltador) {
        this.vistaCreada = new VistaVek(TipoDeVek.SALTADOR, saltador);
    }

    @Override
    public void visitarLuciernaga(Luciernaga luciernaga) {
        this.vistaCreada = new VistaVek(TipoDeVek.LUCIERNAGA, luciernaga);
    }

    @Override
    public void visitarAvispon(Avispon avispon) {
        this.vistaCreada = new VistaVek(TipoDeVek.AVISPON, avispon);
    }
}
