package edu.fiuba.algo3.vistas;

import javafx.scene.layout.Pane;
import java.util.List;

public class VistaTablero extends Pane {
    private static final double ANCHO_TILE = VistaCasilla.ANCHO_TILE;
    private static final double ALTO_TILE = VistaCasilla.ALTO_TILE;
    private static final double OFFSET_X = 344; // Centra el rombo en la ventana
    private static final double OFFSET_Y = 55;

    private final VistaCasilla[][] grilla;

    public VistaTablero(List<VistaCasilla> vistasCasilla) {
        this.setPrefSize(760, 420);

        int maxFilas = 0;
        int maxColumnas = 0;
        for (VistaCasilla vista : vistasCasilla) {
            maxFilas = Math.max(maxFilas, vista.getFila() + 1);
            maxColumnas = Math.max(maxColumnas, vista.getColumna() + 1);
        }
        this.grilla = new VistaCasilla[maxFilas][maxColumnas];

        for (VistaCasilla vista : vistasCasilla) {
            int fila = vista.getFila();
            int columna = vista.getColumna();

            this.grilla[fila][columna] = vista;

            double x = (columna - fila) * (ANCHO_TILE / 2.0) + OFFSET_X;
            double y = (columna + fila) * (ALTO_TILE / 2.0) + OFFSET_Y;

            vista.setLayoutX(x);
            vista.setLayoutY(y);
            this.getChildren().add(vista);
        }
    }

    public VistaCasilla obtenerVistaEn(int columna, int fila) {
        if (fila < 0 || fila >= this.grilla.length || columna < 0 || columna >= this.grilla[fila].length) {
            throw new IllegalArgumentException("No existe la casilla " + columna + "," + fila);
        }
        VistaCasilla vistaCasilla = this.grilla[fila][columna];
        if (vistaCasilla == null) {
            throw new IllegalArgumentException("No existe la casilla " + columna + "," + fila);
        }
        return vistaCasilla;
    }

    public void colocar(VistaUnidad vistaUnidad, int columna, int fila) {
        VistaCasilla vistaCasilla = obtenerVistaEn(columna, fila);
        vistaCasilla.ponerUnidad(vistaUnidad);
    }
}