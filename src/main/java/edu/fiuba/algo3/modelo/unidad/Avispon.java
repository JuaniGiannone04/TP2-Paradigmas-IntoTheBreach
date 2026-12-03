package edu.fiuba.algo3.modelo.unidad;

import edu.fiuba.algo3.modelo.arma.AtaqueCuerpoACuerpoSinEmpuje;

public class Avispon extends Vek {

    public Avispon() {
        this(new Sano());
    }

    public Avispon(EstadoSalud estadoSalud) {
        super(2, 4, estadoSalud, new AtaqueCuerpoACuerpoSinEmpuje(1), new MovimientoVolador());
    }

    @Override
    public void aplicarEfectoAgua() {
    }

    @Override
    public void aplicarEfectoAcido() {

    }

    @Override
    public void aceptar(VisitanteVek visitante) {
        visitante.visitarAvispon(this);
    }
}


