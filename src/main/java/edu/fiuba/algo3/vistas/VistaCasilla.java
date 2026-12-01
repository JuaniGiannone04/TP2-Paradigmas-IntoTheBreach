package edu.fiuba.algo3.vistas;

import javafx.geometry.Pos;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Polygon;

import java.io.InputStream;

public class VistaCasilla extends StackPane {
    private static final double ANCHO_SPRITE = 64;
    private static final double ALTO_TILE = 32;
    private static final double ALTO_SPRITE = 48;
    private final int fila;
    private final int columna;
    private final ImageView imagenTerreno;
    private final Polygon resaltado;
    private final ImageView imagenUnidad;
    private VistaUnidad vistaUnidad;

    private static final Image IMG_SUELO = cargarImagen("/imagenes/terreno/suelo.png");
    private static final Image IMG_MONTANA = cargarImagen("/imagenes/terreno/montana.png");
    private static final Image IMG_EDIFICIO = cargarImagen("/imagenes/terreno/Edificio.png");
    private static final Image IMG_AGUA = cargarImagen("/imagenes/terreno/agua.png");
    private static final Image IMG_ACIDO = cargarImagen("/imagenes/terreno/acido.png");
    private final Polygon resaltadoAtaque;
    public VistaCasilla(int fila, int columna) {
        this.fila = fila;
        this.columna = columna;

        this.imagenTerreno = new ImageView();
        this.imagenTerreno.setPickOnBounds(false);

        this.resaltadoAtaque = new Polygon(
                ANCHO_SPRITE / 2.0, 0.0,
                ANCHO_SPRITE, ALTO_TILE / 2.0,
                ANCHO_SPRITE / 2.0, ALTO_TILE,
                0.0, ALTO_TILE / 2.0
        );
        this.resaltadoAtaque.setFill(Color.rgb(239, 68, 68, 0.45));
        this.resaltadoAtaque.setStroke(Color.CRIMSON);
        this.resaltadoAtaque.setMouseTransparent(true);
        this.resaltadoAtaque.setVisible(false);
        StackPane.setAlignment(this.resaltadoAtaque, Pos.TOP_CENTER);

        this.resaltado = new Polygon(
                ANCHO_SPRITE / 2.0, 0.0,
                ANCHO_SPRITE, ALTO_TILE / 2.0,
                ANCHO_SPRITE / 2.0, ALTO_TILE,
                0.0, ALTO_TILE / 2.0
        );
        this.resaltado.setMouseTransparent(true);
        this.resaltado.setVisible(false);
        StackPane.setAlignment(this.resaltado, Pos.TOP_CENTER);

        this.imagenUnidad = new ImageView();
        this.imagenUnidad.setMouseTransparent(true);
        StackPane.setAlignment(this.imagenUnidad, Pos.TOP_CENTER);

        this.getChildren().addAll(
                this.imagenTerreno,
                this.resaltadoAtaque,
                this.resaltado,
                this.imagenUnidad
        );
    }

    private static Image cargarImagen(String ruta) {
        InputStream stream = VistaCasilla.class.getResourceAsStream(ruta);
        if (stream == null) {
            throw new IllegalArgumentException("No se encontró la imagen: " + ruta);
        }
        return new Image(stream, ANCHO_SPRITE, ALTO_SPRITE, true, false);
    }
    public void resaltarAtaque() {
        this.resaltadoAtaque.setVisible(true);
    }
    public void mostrarSuelo()    { this.imagenTerreno.setImage(IMG_SUELO); }
    public void mostrarMontana()  { this.imagenTerreno.setImage(IMG_MONTANA); }
    public void mostrarEdificio() { this.imagenTerreno.setImage(IMG_EDIFICIO); }
    public void mostrarAgua()     { this.imagenTerreno.setImage(IMG_AGUA); }
    public void mostrarAcido()    { this.imagenTerreno.setImage(IMG_ACIDO); }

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

    public void resaltarObjetivo(){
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
    }

    public void ponerUnidad(VistaUnidad unidad) {
        if (this.vistaUnidad != null) {
            throw new IllegalStateException("La casilla ya está ocupada");
        }
        this.vistaUnidad = unidad;
        StackPane.setAlignment(unidad, Pos.TOP_CENTER);
        unidad.setTranslateY(-30);
        this.getChildren().add(unidad);
    }

    public VistaUnidad quitarUnidad() {
        VistaUnidad retirada = this.vistaUnidad;
        this.getChildren().remove(retirada);
        this.vistaUnidad = null;
        return retirada;
    }

    public VistaUnidad getVistaUnidad() {
        return this.vistaUnidad;
    }





}