package edu.fiuba.algo3.modelo.IA;

import edu.fiuba.algo3.modelo.ubicacion.Casilla;
import edu.fiuba.algo3.modelo.ubicacion.Tablero;
import edu.fiuba.algo3.modelo.unidad.Vek;

import java.util.ArrayList;
import java.util.List;

public class IAVek {

    private final PrioridadVek prioridades;

    public IAVek(PrioridadVek prioridades) {
        this.prioridades = prioridades;
    }

    public IAVek() {
        this(new PrioridadEdificio(new PrioridadMech(new PrioridadAcercamiento(null))));
    }

    public DecisionVek decidir(Tablero tablero, Vek vek) {
        Casilla casillaActual = vek.getCasillaActual();
        List<Casilla> alcanzables = new ArrayList<>();

        if (casillaActual != null && casillaActual.permitePermanecerA(vek)) {
            alcanzables.add(casillaActual);
        }

        alcanzables.addAll(tablero.casillasAlcanzablesDesde(casillaActual, vek, vek.getMovimientoMaximo()));

        return prioridades.evaluar(vek, tablero, alcanzables);
    }
}

