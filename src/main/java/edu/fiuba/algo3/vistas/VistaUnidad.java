package edu.fiuba.algo3.vistas;

import edu.fiuba.algo3.modelo.unidad.Unidad;
import javafx.geometry.Pos;
import javafx.geometry.Rectangle2D;
import javafx.scene.control.Label;
import javafx.scene.effect.DropShadow;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;

import java.io.IOException;
import java.io.InputStream;
import java.io.UncheckedIOException;


public abstract class VistaUnidad extends VBox {

    protected final ImageView imagen;
    private final Label etiquetaVida;
    private final Label etiquetaContaminado;

    public boolean esSeleccionable() { return false; }
    public abstract Unidad obtenerUnidad();

    public void ubicarEn(VistaTablero tablero, int columna, int fila) {
        tablero.colocar(this, columna, fila);
    }

    protected VistaUnidad(String ruta, int ancho, double rx, double ry, double rw, double rh) {
        super(1);
        this.setAlignment(Pos.BOTTOM_CENTER);

        Image fuente = cargarImagen(ruta);
        this.imagen = new ImageView(fuente);
        this.imagen.setViewport(new Rectangle2D(
                fuente.getWidth() * rx,
                fuente.getHeight() * ry,
                fuente.getWidth() * rw,
                fuente.getHeight() * rh
        ));
        imagen.setFitWidth(ancho);
        imagen.setPreserveRatio(true);
        imagen.setSmooth(true);

        this.etiquetaVida = new Label();
        this.etiquetaVida.setStyle(
                "-fx-background-color: rgba(15, 23, 42, 0.88);" +
                "-fx-text-fill: #f8fafc;" +
                "-fx-font-size: 9px;" +
                "-fx-font-weight: bold;" +
                "-fx-padding: 1 3 1 3;" +
                "-fx-background-radius: 5;");
        this.etiquetaVida.setMouseTransparent(true);

        this.etiquetaContaminado = new Label("ÁCIDO");
        this.etiquetaContaminado.setStyle(
                "-fx-background-color: #84cc16;" +
                "-fx-text-fill: #052e16;" +
                "-fx-font-size: 8px;" +
                "-fx-font-weight: bold;" +
                "-fx-padding: 1 3 1 3;" +
                "-fx-background-radius: 5;");
        this.etiquetaContaminado.setMouseTransparent(true);
        this.etiquetaContaminado.setVisible(false);
        this.etiquetaContaminado.managedProperty().bind(this.etiquetaContaminado.visibleProperty());

        HBox panelEstado = new HBox(2, this.etiquetaVida, this.etiquetaContaminado);
        panelEstado.setAlignment(Pos.CENTER);
        panelEstado.setMouseTransparent(true);

        this.getChildren().addAll(panelEstado, imagen);
    }

    private Image cargarImagen(String ruta) {
        try (InputStream stream = getClass().getResourceAsStream(ruta)) {
            if (stream == null) {
                throw new IllegalArgumentException("No se encontró la imagen: " + ruta);
            }
            return new Image(stream, 200, 0, true, true);
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
    }

    public void actualizarEstado() {
        Unidad unidad = obtenerUnidad();
        etiquetaVida.setText("♥ " + unidad.getVidaActual() + "/" + unidad.getVidaMaxima());

        boolean contaminado = unidad.estaContaminado();
        etiquetaContaminado.setVisible(contaminado);
        imagen.setEffect(contaminado ? new DropShadow(10, Color.LIMEGREEN) : null);
    }


}







