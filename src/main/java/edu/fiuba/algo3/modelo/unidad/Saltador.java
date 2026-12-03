package edu.fiuba.algo3.modelo.unidad;

import edu.fiuba.algo3.modelo.arma.AtaqueCuerpoACuerpoSinEmpuje;

public class Saltador extends Vek {

    public Saltador(){
        this(new Sano());
    }

    public Saltador(EstadoSalud estadoSalud) {
        super(2, 3, estadoSalud, new AtaqueCuerpoACuerpoSinEmpuje(2), new MovimientoTerrestreVek());
    }

    @Override
    public void aceptar(VisitanteVek visitante) {
        visitante.visitarSaltador(this);
    }

}