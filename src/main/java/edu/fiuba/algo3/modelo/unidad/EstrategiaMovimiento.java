package edu.fiuba.algo3.modelo.unidad;

import edu.fiuba.algo3.modelo.terreno.Terreno;
import edu.fiuba.algo3.modelo.ubicacion.Casilla;

public interface EstrategiaMovimiento {
    boolean puedeAtravesar(Casilla casilla);
    boolean puedeTransitar(Terreno terreno);
    boolean puedeDetenerseEn(Terreno terreno);

    default boolean puedeTerminarEn(Casilla casilla) {
        return !casilla.estaOcupada() && puedeDetenerseEn(casilla.getTerreno());
    }
}
