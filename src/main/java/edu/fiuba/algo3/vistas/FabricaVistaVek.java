package edu.fiuba.algo3.vistas;

import edu.fiuba.algo3.modelo.unidad.Avispon;
import edu.fiuba.algo3.modelo.unidad.Luciernaga;
import edu.fiuba.algo3.modelo.unidad.Saltador;
import edu.fiuba.algo3.modelo.unidad.Vek;
import edu.fiuba.algo3.modelo.unidad.VisitanteVek;

public class FabricaVistaVek implements VisitanteVek<VistaVek> {

    public VistaVek crear(Vek vek) {
        return vek.aceptar(this);
    }

    @Override
    public VistaVek visitarSaltador(Saltador saltador) {
        return new VistaVek(TipoDeVek.SALTADOR, saltador);
    }

    @Override
    public VistaVek visitarLuciernaga(Luciernaga luciernaga) {
        return new VistaVek(TipoDeVek.LUCIERNAGA, luciernaga);
    }

    @Override
    public VistaVek visitarAvispon(Avispon avispon) {
        return new VistaVek(TipoDeVek.AVISPON, avispon);
    }
}
