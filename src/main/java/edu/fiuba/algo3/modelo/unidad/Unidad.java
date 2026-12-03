package edu.fiuba.algo3.modelo.unidad;

import edu.fiuba.algo3.modelo.terreno.Terreno;
import edu.fiuba.algo3.modelo.ubicacion.Casilla;
import edu.fiuba.algo3.modelo.ubicacion.Celda;

public interface Unidad {
    void recibirDanio(int danio);
    void aplicarEfectoAgua();
    void aplicarEfectoAcido();
    boolean puedeTransitar(Terreno terreno);
    default boolean puedeAtravesar(Casilla casilla) {
        return !casilla.estaOcupada() && puedeTransitar(casilla.getTerreno());
    }
    default boolean puedeTerminarEn(Casilla casilla) {
        return !casilla.estaOcupada() && puedeTransitar(casilla.getTerreno());
    }
    default boolean puedeDetenerseEn(Terreno terreno) {
        return puedeTransitar(terreno);
    }
    void atacar(Celda origen, Celda destino);
    int getVidaActual();
    default int getVidaMaxima() { return getVidaActual(); }
    boolean estaContaminado();
    void asignarCasilla(Casilla casilla);
    void abandonarCasilla();
    default void darPaso() {}
    default int guardarPasos() { return 0; }
    default void restaurarPasos(int pasos) {}
    int getMovimientoMaximo();
}