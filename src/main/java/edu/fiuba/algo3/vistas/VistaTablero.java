package edu.fiuba.algo3.vistas;

import edu.fiuba.algo3.modelo.ubicacion.Casilla;
import edu.fiuba.algo3.modelo.unidad.Mech;
import javafx.geometry.HPos;
import javafx.geometry.Pos;
import javafx.geometry.VPos;
import javafx.scene.layout.GridPane;

import java.util.Map;
import java.util.function.BiConsumer;

public class VistaTablero extends GridPane {
    private final Map<Casilla, VistaCasilla> vistasPorCasilla;

    public VistaTablero(Map<Casilla, VistaCasilla> vistasPorCasilla) {
        this.vistasPorCasilla = vistasPorCasilla;
        this.setAlignment(Pos.CENTER);
        this.setHgap(2);
        this.setVgap(2);

        for (VistaCasilla vistaCasilla : vistasPorCasilla.values()) {
            this.add(vistaCasilla, vistaCasilla.getColumna(), vistaCasilla.getFila());
        }
    }

    public void colocar(VistaUnidad vista, int columna, int fila) {
        obtenerVistaEn(columna, fila).ponerUnidad(vista);
    }

    public VistaCasilla obtenerVistaEn(int columna, int fila) {
        for (VistaCasilla vc : vistasPorCasilla.values()) {
            if (vc.getColumna() == columna && vc.getFila() == fila) {
                return vc;
            }
        }
        throw new IllegalArgumentException("No existe la casilla " + columna + "," + fila);
    }

    public void alClickearCasillas(java.util.function.Consumer<VistaCasilla> accion) {
        for (VistaCasilla vc : vistasPorCasilla.values()) {
            vc.alHacerClick(() -> accion.accept(vc));
        }
    }


    public void actualizar() {
        this.vistasPorCasilla.values().forEach(VistaCasilla::actualizar);
    }

    public VistaCasilla obtenerVistaDe(Casilla casilla) {
        return this.vistasPorCasilla.get(casilla);
    }
}