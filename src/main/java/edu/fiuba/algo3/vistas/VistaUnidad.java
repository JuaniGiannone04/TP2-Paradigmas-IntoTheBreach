package edu.fiuba.algo3.vistas;

import edu.fiuba.algo3.modelo.unidad.Unidad;
import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.effect.DropShadow;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;


public abstract class VistaUnidad extends StackPane {

    protected final ImageView imagen;
    private final Label etiquetaVida;
    private final Label etiquetaContaminado;

    public boolean esSeleccionable() { return false; }
    public abstract Unidad obtenerUnidad();

    public void ubicarEn(VistaTablero tablero, int columna, int fila) {
        tablero.colocar(this, columna, fila);
    }


    protected VistaUnidad(String ruta, int ancho) {
        Image fuente = new Image(getClass().getResource(ruta).toExternalForm());
        this.imagen = new ImageView(fuente);
        imagen.setFitWidth(ancho);
        imagen.setPreserveRatio(true);
        imagen.setSmooth(false);

        this.etiquetaVida = new Label();
        this.etiquetaVida.setStyle(
                "-fx-background-color: rgba(15, 23, 42, 0.88);" +
                "-fx-text-fill: #f8fafc;" +
                "-fx-font-size: 10px;" +
                "-fx-font-weight: bold;" +
                "-fx-padding: 1 4 1 4;" +
                "-fx-background-radius: 5;");
        this.etiquetaVida.setMouseTransparent(true);

        this.etiquetaContaminado = new Label("ÁCIDO");
        this.etiquetaContaminado.setStyle(
                "-fx-background-color: #84cc16;" +
                "-fx-text-fill: #052e16;" +
                "-fx-font-size: 9px;" +
                "-fx-font-weight: bold;" +
                "-fx-padding: 1 4 1 4;" +
                "-fx-background-radius: 5;");
        this.etiquetaContaminado.setMouseTransparent(true);
        this.etiquetaContaminado.setVisible(false);
        this.etiquetaContaminado.managedProperty().bind(this.etiquetaContaminado.visibleProperty());

        HBox panelEstado = new HBox(3, this.etiquetaVida, this.etiquetaContaminado);
        panelEstado.setAlignment(Pos.CENTER);
        panelEstado.setMouseTransparent(true);
        StackPane.setAlignment(panelEstado, Pos.BOTTOM_CENTER);
        panelEstado.setTranslateY(6);

        this.getChildren().addAll(imagen, panelEstado);
    }

    public void actualizarEstado() {
        Unidad unidad = obtenerUnidad();
        etiquetaVida.setText("♥ " + unidad.getVidaActual() + "/" + unidad.getVidaMaxima());

        boolean contaminado = unidad.estaContaminado();
        etiquetaContaminado.setVisible(contaminado);
        imagen.setEffect(contaminado ? new DropShadow(10, Color.LIMEGREEN) : null);
    }


}







