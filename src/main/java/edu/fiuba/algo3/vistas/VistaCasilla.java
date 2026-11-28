package edu.fiuba.algo3.vistas;

import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;

public class VistaCasilla extends StackPane {
    private static final int TAMANIO = 70;

    private final int fila;
    private final int columna;
    private final Rectangle fondo;
    private final Label etiquetaTerreno;
    private final Label etiquetaUnidad;

    public VistaCasilla(int fila, int columna) {
        this.fila = fila;
        this.columna = columna;

        this.fondo = new Rectangle(TAMANIO, TAMANIO);
        this.fondo.setStroke(Color.DARKSLATEGRAY);

        this.etiquetaTerreno = new Label();
        this.etiquetaTerreno.setStyle("-fx-font-size: 10px; -fx-text-fill: #333333;");
        StackPane.setAlignment(this.etiquetaTerreno, Pos.TOP_LEFT);

        this.etiquetaUnidad = new Label();
        this.etiquetaUnidad.setStyle("-fx-font-weight: bold; -fx-font-size: 12px;");

        this.getChildren().addAll(this.fondo, this.etiquetaTerreno, this.etiquetaUnidad);
    }

    public void mostrarSuelo()    { this.actualizarTerreno(Color.BEIGE, "Suelo"); }
    public void mostrarMontana()  { this.actualizarTerreno(Color.DIMGRAY, "Montaña"); }
    public void mostrarEdificio() { this.actualizarTerreno(Color.STEELBLUE, "Edificio"); }
    public void mostrarAgua()     { this.actualizarTerreno(Color.DEEPSKYBLUE, "Agua"); }
    public void mostrarAcido()    { this.actualizarTerreno(Color.YELLOWGREEN, "Ácido"); }

    private void actualizarTerreno(Color color, String nombre) {
        this.fondo.setFill(color);
        this.etiquetaTerreno.setText(nombre);
    }

    public int getFila() {
        return this.fila;
    }

    public int getColumna() {
        return this.columna;
    }
}