package edu.fiuba.algo3.vistas;

import javafx.geometry.Pos;
import javafx.geometry.Rectangle2D;
import javafx.scene.Cursor;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Region;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Polygon;

import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class VistaCasilla extends StackPane {
    static final double ANCHO_TILE = 72;
    static final double ALTO_TILE = 36;
    private static final double ALTO_BLOQUE_SUELO = 51;
    private static final double ALTO_BLOQUE_TERRENO = 52;
    private static final double ALTO_BLOQUE_MONTANA = 60;
    private static final double OFFSET_MONTANA_Y = -11;

    private final int fila;
    private final int columna;
    private final ImageView imagenTerreno;
    private final ImageView imagenEstructura;
    private final Polygon areaClick;
    private final Polygon resaltado;
    private VistaUnidad vistaUnidad;

    private static final Image IMG_SUELO = cargarImagen("/imagenes/terreno/suelo.png");
    private static final Image IMG_MONTANA = cargarImagen("/imagenes/terreno/montana.png");
    private static final Image IMG_EDIFICIO = cargarImagen("/imagenes/terreno/Edificio.png");
    private static final Image IMG_AGUA = cargarImagen("/imagenes/terreno/agua.png");
    private static final Image IMG_ACIDO = cargarImagen("/imagenes/terreno/acido.png");

    private static final Rectangle2D VIEWPORT_SUELO = recorteProporcional(IMG_SUELO, 380 / 2400.0, 40 / 1369.0, 1772 / 2400.0, 1300 / 1369.0);
    private static final Rectangle2D VIEWPORT_AGUA = recorteProporcional(IMG_AGUA, 284 / 2400.0, 184 / 1792.0, 1912 / 2400.0, 1424 / 1792.0);
    private static final Rectangle2D VIEWPORT_ACIDO = recorteProporcional(IMG_ACIDO, 484 / 2400.0, 172 / 1493.0, 1572 / 2400.0, 1200 / 1493.0);
    private static final Rectangle2D VIEWPORT_MONTANA = recorteProporcional(IMG_MONTANA, 496 / 2400.0, 40 / 1369.0, 1548 / 2400.0, 1300 / 1369.0);
    private static final Rectangle2D VIEWPORT_EDIFICIO = recorteProporcional(IMG_EDIFICIO, 268 / 1274.0, 32 / 1235.0, 740 / 1274.0, 1176 / 1235.0);

    private final Polygon resaltadoAtaque;
    private final Polygon resaltadoEmergencia;
    private final Label etiquetaEmergencia;
    private final Label etiquetaOrdenAtaque;
    private final List<Integer> ordenesAtaque = new ArrayList<>();

    public VistaCasilla(int fila, int columna) {
        this.fila = fila;
        this.columna = columna;

        this.setMinSize(ANCHO_TILE, ALTO_TILE);
        this.setPrefSize(ANCHO_TILE, ALTO_TILE);
        this.setMaxSize(ANCHO_TILE, ALTO_TILE);
        this.setPickOnBounds(false);

        this.imagenTerreno = new ImageView();
        this.imagenTerreno.setMouseTransparent(true);
        this.imagenTerreno.setFitWidth(ANCHO_TILE);
        this.imagenTerreno.setPreserveRatio(false);
        StackPane.setAlignment(this.imagenTerreno, Pos.TOP_CENTER);

        this.areaClick = crearRomboResaltado();
        this.areaClick.setFill(Color.TRANSPARENT);
        this.areaClick.setPickOnBounds(false);
        StackPane.setAlignment(this.areaClick, Pos.TOP_CENTER);

        this.imagenEstructura = new ImageView();
        this.imagenEstructura.setFitWidth(42);
        this.imagenEstructura.setPreserveRatio(true);
        this.imagenEstructura.setMouseTransparent(true);
        this.imagenEstructura.setVisible(false);
        StackPane.setAlignment(this.imagenEstructura, Pos.BOTTOM_CENTER);
        this.imagenEstructura.setTranslateY(-6);

        this.resaltadoEmergencia = crearRomboResaltado();
        this.resaltadoEmergencia.setFill(Color.rgb(245, 158, 11, 0.35));
        this.resaltadoEmergencia.setStroke(Color.DARKORANGE);
        this.resaltadoEmergencia.setStrokeWidth(2.0);
        this.resaltadoEmergencia.getStrokeDashArray().addAll(6.0, 4.0);
        this.resaltadoEmergencia.setMouseTransparent(true);
        this.resaltadoEmergencia.setVisible(false);
        StackPane.setAlignment(this.resaltadoEmergencia, Pos.TOP_CENTER);

        this.resaltadoAtaque = crearRomboResaltado();
        this.resaltadoAtaque.setFill(Color.rgb(239, 68, 68, 0.45));
        this.resaltadoAtaque.setStroke(Color.CRIMSON);
        this.resaltadoAtaque.setMouseTransparent(true);
        this.resaltadoAtaque.setVisible(false);
        StackPane.setAlignment(this.resaltadoAtaque, Pos.TOP_CENTER);

        this.resaltado = crearRomboResaltado();
        this.resaltado.setMouseTransparent(true);
        this.resaltado.setVisible(false);
        StackPane.setAlignment(this.resaltado, Pos.TOP_CENTER);

        this.etiquetaOrdenAtaque = new Label();
        this.etiquetaOrdenAtaque.setStyle(
                "-fx-background-color: #dc2626;" +
                "-fx-text-fill: #ffffff;" +
                "-fx-font-size: 11px;" +
                "-fx-font-weight: bold;" +
                "-fx-padding: 1 5 1 5;" +
                "-fx-background-radius: 8;" +
                "-fx-border-color: #ffffff;" +
                "-fx-border-width: 1;" +
                "-fx-border-radius: 8;");
        this.etiquetaOrdenAtaque.setMouseTransparent(true);
        this.etiquetaOrdenAtaque.setVisible(false);
        this.etiquetaOrdenAtaque.setTranslateY(6);
        StackPane.setAlignment(this.etiquetaOrdenAtaque, Pos.TOP_CENTER);

        this.etiquetaEmergencia = new Label("⚠ VEK");
        this.etiquetaEmergencia.setStyle(
                "-fx-background-color: #f59e0b;" +
                "-fx-text-fill: #1c1917;" +
                "-fx-font-size: 10px;" +
                "-fx-font-weight: bold;" +
                "-fx-padding: 1 4 1 4;" +
                "-fx-background-radius: 6;");
        this.etiquetaEmergencia.setMouseTransparent(true);
        this.etiquetaEmergencia.setVisible(false);
        StackPane.setAlignment(this.etiquetaEmergencia, Pos.BOTTOM_CENTER);

        this.getChildren().addAll(
                this.imagenTerreno,
                this.areaClick,
                this.resaltadoEmergencia,
                this.resaltadoAtaque,
                this.resaltado,
                this.imagenEstructura,
                this.etiquetaOrdenAtaque,
                this.etiquetaEmergencia
        );
    }

    private Polygon crearRomboResaltado() {
        return new Polygon(
                ANCHO_TILE / 2.0, 0.0,
                ANCHO_TILE, ALTO_TILE / 2.0,
                ANCHO_TILE / 2.0, ALTO_TILE,
                0.0, ALTO_TILE / 2.0
        );
    }

    private static Image cargarImagen(String ruta) {
        InputStream stream = VistaCasilla.class.getResourceAsStream(ruta);
        if (stream == null) {
            throw new IllegalArgumentException("No se encontró la imagen: " + ruta);
        }
        return new Image(stream, 256, 0, true, false);
    }

    private static Rectangle2D recorteProporcional(Image imagen, double rx, double ry, double rw, double rh) {
        return new Rectangle2D(
                imagen.getWidth() * rx,
                imagen.getHeight() * ry,
                imagen.getWidth() * rw,
                imagen.getHeight() * rh
        );
    }

    private void configurarTerrenoBase(Image imagen, Rectangle2D viewport, double alto, double translateY) {
        this.imagenTerreno.setImage(imagen);
        this.imagenTerreno.setViewport(viewport);
        this.imagenTerreno.setFitHeight(alto);
        this.imagenTerreno.setTranslateY(translateY);
        this.imagenEstructura.setVisible(false);
    }

    public void resaltarAtaque() {
        this.resaltadoAtaque.setVisible(true);
    }

    public void resaltarAtaque(int orden) {
        this.resaltadoAtaque.setVisible(true);
        this.ordenesAtaque.add(orden);
        String textoOrden = this.ordenesAtaque.stream()
                .map(numero -> "#" + numero)
                .collect(Collectors.joining(", "));
        this.etiquetaOrdenAtaque.setText(textoOrden);
        this.etiquetaOrdenAtaque.setVisible(true);
        this.etiquetaOrdenAtaque.toFront();
    }

    public void resaltarEmergencia() {
        this.resaltadoEmergencia.setVisible(true);
        this.etiquetaEmergencia.setVisible(true);
        this.etiquetaEmergencia.toFront();
    }

    public void quitarResaltadoEmergencia() {
        this.resaltadoEmergencia.setVisible(false);
        this.etiquetaEmergencia.setVisible(false);
    }

    public void mostrarSuelo() {
        configurarTerrenoBase(IMG_SUELO, VIEWPORT_SUELO, ALTO_BLOQUE_SUELO, 0);
    }

    public void mostrarMontana() {
        configurarTerrenoBase(IMG_MONTANA, VIEWPORT_MONTANA, ALTO_BLOQUE_MONTANA, OFFSET_MONTANA_Y);
    }

    public void mostrarEdificio() {
        configurarTerrenoBase(IMG_SUELO, VIEWPORT_SUELO, ALTO_BLOQUE_SUELO, 0);
        this.imagenEstructura.setImage(IMG_EDIFICIO);
        this.imagenEstructura.setViewport(VIEWPORT_EDIFICIO);
        this.imagenEstructura.setVisible(true);
    }

    public void mostrarAgua() {
        configurarTerrenoBase(IMG_AGUA, VIEWPORT_AGUA, ALTO_BLOQUE_TERRENO, 0);
    }

    public void mostrarAcido() {
        configurarTerrenoBase(IMG_ACIDO, VIEWPORT_ACIDO, ALTO_BLOQUE_TERRENO, 0);
    }

    public int getFila() {
        return this.fila;
    }

    public int getColumna() {
        return this.columna;
    }

    public void resaltarMovimiento() {
        this.resaltado.setFill(Color.rgb(80, 220, 120, 0.40));
        this.resaltado.setStroke(Color.LIMEGREEN);
        this.resaltado.setVisible(true);
    }

    public void resaltarObjetivo() {
        this.resaltado.setFill(Color.rgb(168, 85, 247, 0.25));
        this.resaltado.setStroke(Color.PURPLE);
        this.resaltado.setVisible(true);
    }

    public void resaltarSeleccion() {
        this.resaltado.setFill(Color.rgb(255, 215, 0, 0.35));
        this.resaltado.setStroke(Color.GOLD);
        this.resaltado.setVisible(true);
    }

    public void quitarResaltado() {
        this.resaltado.setVisible(false);
    }

    public void quitarResaltadoAtaque() {
        this.resaltadoAtaque.setVisible(false);
        this.ordenesAtaque.clear();
        this.etiquetaOrdenAtaque.setVisible(false);
    }

    public void ponerUnidad(VistaUnidad unidad) {
        if (this.vistaUnidad != null) {
            throw new IllegalStateException("La casilla ya está ocupada");
        }
        this.vistaUnidad = unidad;
        unidad.setMouseTransparent(true);
        unidad.setMaxSize(Region.USE_PREF_SIZE, Region.USE_PREF_SIZE);
        StackPane.setAlignment(unidad, Pos.BOTTOM_CENTER);
        unidad.setTranslateY(-8);
        this.areaClick.setCursor(unidad.esSeleccionable() ? Cursor.HAND : Cursor.DEFAULT);
        this.getChildren().add(unidad);
        this.etiquetaOrdenAtaque.toFront();
        this.etiquetaEmergencia.toFront();
    }

    public VistaUnidad quitarUnidad() {
        VistaUnidad retirada = this.vistaUnidad;
        this.getChildren().remove(retirada);
        this.vistaUnidad = null;
        this.areaClick.setCursor(Cursor.DEFAULT);
        return retirada;
    }

    public VistaUnidad getVistaUnidad() {
        return this.vistaUnidad;
    }
}
