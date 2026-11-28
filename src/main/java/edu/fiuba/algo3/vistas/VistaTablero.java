package edu.fiuba.algo3.vistas;

import javafx.scene.layout.Pane;
import java.util.List;

public class VistaTablero extends Pane {
    private static final double ANCHO_TILE = 64;
    private static final double ALTO_TILE = 32;
    private static final double OFFSET_X = 350; // Centra el rombo en la ventana
    private static final double OFFSET_Y = 80;

    public VistaTablero(List<VistaCasilla> vistasCasilla) {
        this.setPrefSize(800, 600);

        for (VistaCasilla vista : vistasCasilla) {
            int fila = vista.getFila();
            int columna = vista.getColumna();

            double x = (columna - fila) * (ANCHO_TILE / 2.0) + OFFSET_X;
            double y = (columna + fila) * (ALTO_TILE / 2.0) + OFFSET_Y;

            vista.setLayoutX(x);
            vista.setLayoutY(y);
            this.getChildren().add(vista);
        }
    }
}