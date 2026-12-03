package edu.fiuba.algo3.vistas;

import edu.fiuba.algo3.modelo.Juego;
import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;

public class VistaEstadoTurno extends VBox {

    private final Juego juego;
    private final Label labelTurno;
    private final Label labelDeshacer;

    public VistaEstadoTurno(Juego juego) {
        super(4);
        this.juego = juego;
        this.setAlignment(Pos.CENTER_LEFT);

        this.labelTurno = new Label();
        this.labelTurno.setStyle(
                "-fx-font-size: 14px;" +
                "-fx-font-weight: bold;" +
                "-fx-text-fill: #0f172a;");

        this.labelDeshacer = new Label();

        this.getChildren().addAll(labelTurno, labelDeshacer);
        actualizar(true);
    }

    public void actualizar(boolean deshacerDisponible) {
        labelTurno.setText(String.format("Turno %d / %d", juego.numeroTurno(), juego.totalTurnos()));

        if (deshacerDisponible) {
            labelDeshacer.setText("Deshacer: ✓ Disponible");
            labelDeshacer.setStyle(
                    "-fx-background-color: #14532d;" +
                    "-fx-text-fill: #bbf7d0;" +
                    "-fx-font-size: 12px;" +
                    "-fx-font-weight: bold;" +
                    "-fx-padding: 3 8 3 8;" +
                    "-fx-background-radius: 6;");
        } else {
            labelDeshacer.setText("Deshacer: ✕ Usado");
            labelDeshacer.setStyle(
                    "-fx-background-color: #334155;" +
                    "-fx-text-fill: #cbd5e1;" +
                    "-fx-font-size: 12px;" +
                    "-fx-font-weight: bold;" +
                    "-fx-padding: 3 8 3 8;" +
                    "-fx-background-radius: 6;");
        }
    }
}
