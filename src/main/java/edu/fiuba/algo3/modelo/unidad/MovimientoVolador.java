package edu.fiuba.algo3.modelo.unidad;

import edu.fiuba.algo3.modelo.terreno.Terreno;
import edu.fiuba.algo3.modelo.ubicacion.Casilla;

public class MovimientoVolador implements EstrategiaMovimiento {

    @Override
    public boolean puedeAtravesar(Casilla casilla) {
        return true;
    }

    @Override
    public boolean puedeTransitar(Terreno terreno) {
        return terreno.esOcupable();
    }

    @Override
    public boolean puedeDetenerseEn(Terreno terreno) {
        return terreno.esOcupable();
    }
}
