package edu.fiuba.algo3.vistas;

import edu.fiuba.algo3.modelo.Juego;
import javafx.application.Platform;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;

public class VistaFinPartida extends StackPane {

    private final Label titulo;
    private final Label subtitulo;
    private final Label etiquetaVeksEliminados;
    private final Label etiquetaRedElectrica;
    private ReproductorSonido sonidoVictoria;
    private ReproductorSonido sonidoDerrota;

    public VistaFinPartida() {
        this.setVisible(false);
        this.setStyle("-fx-background-color: rgba(15, 23, 42, 0.78);");

        this.titulo = new Label();
        this.subtitulo = new Label();
        this.subtitulo.setStyle("-fx-font-size: 14px; -fx-text-fill: #e2e8f0;");
        this.subtitulo.setWrapText(true);

        this.etiquetaVeksEliminados = new Label();
        this.etiquetaVeksEliminados.setStyle("-fx-font-size: 15px; -fx-font-weight: bold; -fx-text-fill: #f8fafc;");

        this.etiquetaRedElectrica = new Label();
        this.etiquetaRedElectrica.setStyle("-fx-font-size: 15px; -fx-font-weight: bold; -fx-text-fill: #facc15;");

        Button botonCerrar = new Button("Cerrar");
        botonCerrar.setStyle(
                "-fx-background-color: #2563eb;" +
                "-fx-text-fill: #ffffff;" +
                "-fx-font-size: 13px;" +
                "-fx-font-weight: bold;" +
                "-fx-background-radius: 6;" +
                "-fx-padding: 8 20 8 20;");
        botonCerrar.setOnAction(evento -> Platform.exit());

        VBox tarjeta = new VBox(14, titulo, subtitulo, etiquetaVeksEliminados, etiquetaRedElectrica, botonCerrar);
        tarjeta.setAlignment(Pos.CENTER);
        tarjeta.setPadding(new Insets(28));
        tarjeta.setMaxWidth(420);
        tarjeta.setMaxHeight(280);
        tarjeta.setStyle(
                "-fx-background-color: #1e293b;" +
                "-fx-border-color: #475569;" +
                "-fx-border-width: 2;" +
                "-fx-border-radius: 12;" +
                "-fx-background-radius: 12;");

        this.getChildren().add(tarjeta);

        this.sonidoVictoria = new ReproductorSonido("/sonidos/partidaGanada.wav");
        this.sonidoDerrota = new ReproductorSonido("/sonidos/partidaPerdida.wav");

    }

    public void actualizar(Juego juego) {
        if (juego.partidaEnCurso()) {
            this.setVisible(false);
            return;
        }

        if (juego.fueGanada()) {
            titulo.setText("¡VICTORIA!");
            titulo.setStyle("-fx-font-size: 28px; -fx-font-weight: bold; -fx-text-fill: #4ade80;");
            subtitulo.setText("La ciudad sobrevivió los 5 turnos de la misión.");
            sonidoVictoria.reproducir();
        } else {
            titulo.setText("DERROTA");
            titulo.setStyle("-fx-font-size: 28px; -fx-font-weight: bold; -fx-text-fill: #f87171;");
            subtitulo.setText("La misión fracasó antes de completar los 5 turnos.");
            sonidoDerrota.reproducir();
        }

        etiquetaVeksEliminados.setText("Veks eliminados: " + juego.cantidadVeksEliminados());
        etiquetaRedElectrica.setText(String.format(
                "Red Eléctrica final: %d / %d",
                juego.getEnergiaRedElectrica(),
                juego.getRedElectrica().getEnergiaMaxima()
        ));

        this.setVisible(true);
    }
}
