package edu.fiuba.algo3.vistas;

import javafx.geometry.Pos;
import javafx.scene.layout.GridPane;
import java.util.List;

public class VistaTablero extends GridPane {
    public VistaTablero(List<VistaCasilla> vistasCasilla) {
        this.setAlignment(Pos.CENTER);
        this.setHgap(2);
        this.setVgap(2);

        for (VistaCasilla vistaCasilla : vistasCasilla) {
            this.add(vistaCasilla, vistaCasilla.getColumna(), vistaCasilla.getFila());
        }
    }
}