package edu.fiuba.algo3.modelo.unidad;

import edu.fiuba.algo3.modelo.terreno.Terreno;
import edu.fiuba.algo3.modelo.ubicacion.Casilla;

public class MovimientoTerrestreVek implements EstrategiaMovimiento {

    @Override
    public boolean puedeAtravesar(Casilla casilla) {
        return !casilla.estaOcupada() && puedeTransitar(casilla.getTerreno());
    }

    @Override
    public boolean puedeTransitar(Terreno terreno) {
        return terreno.esTransitablePorTerrestre();
    }

    @Override
    public boolean puedeDetenerseEn(Terreno terreno) {
        return terreno.esSeguroParaVekTerrestre();
    }
}
