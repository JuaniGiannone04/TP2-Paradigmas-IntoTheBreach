package edu.fiuba.algo3.vistas;

import javafx.animation.PauseTransition;
import javafx.scene.control.Label;
import javafx.util.Duration;

public class VistaMensaje extends Label {

    private final PauseTransition pausa = new PauseTransition(Duration.seconds(3));

    public VistaMensaje() {
        this.setStyle(
                "-fx-background-color: #1e3a8a;" +
                        "-fx-text-fill: #7dd3fc;" +
                        "-fx-font-weight: bold;" +
                        "-fx-padding: 6 12 6 12;" +
                        "-fx-background-radius: 6;");
        this.setVisible(false);
        pausa.setOnFinished(e -> this.setVisible(false));
    }

    public void mostrar(String texto) {
        this.setText(texto);
        this.setVisible(true);
        pausa.playFromStart();
    }
}
