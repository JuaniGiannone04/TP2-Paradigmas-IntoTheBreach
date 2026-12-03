package edu.fiuba.algo3.modelo.unidad;

import edu.fiuba.algo3.modelo.arma.EscupitajoAcido;
import edu.fiuba.algo3.modelo.ubicacion.Celda;
import edu.fiuba.algo3.modelo.ubicacion.Direccion;

public class Luciernaga extends Vek {

    public Luciernaga(){
        this(new Sano());
    }

    public Luciernaga(EstadoSalud estadoSalud) {
        super(3, 2, estadoSalud, new EscupitajoAcido(), new MovimientoTerrestreVek());
    }

    @Override
    public void aplicarEfectoAgua() {
        this.recibirDanio(this.getVidaActual());
    }

    @Override
    public Celda celdaAtacada(Direccion direccion) {
        if (this.getCasillaActual() == null || direccion == null) {
            return null;
        }
        return this.getCasillaActual().primerImpactoHacia(direccion);
    }

    @Override
    public <T> T aceptar(VisitanteVek<T> visitante) {
        return visitante.visitarLuciernaga(this);
    }

}
