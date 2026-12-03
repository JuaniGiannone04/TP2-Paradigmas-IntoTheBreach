package edu.fiuba.algo3.vistas;

import edu.fiuba.algo3.modelo.unidad.Mech;
import edu.fiuba.algo3.modelo.unidad.Unidad;
import javafx.geometry.Pos;
import javafx.scene.Cursor;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Polygon;

public class VistaMech extends VistaUnidad {
    private Mech mech;
    private VistaCasilla casillaActual;
    private final Polygon indicadorSeleccion;
    private final ReproductorSonido sonidoInicializando;

    @Override
    public boolean esSeleccionable() { return true; }

    @Override
    public Unidad obtenerUnidad() {
        return this.mech;
    }

    public VistaMech(TipoDeMech tipo, Mech mech) {
        super(tipo.ruta(), tipo.ancho());
        this.setCursor(Cursor.HAND);
        this.mech = mech;

        this.indicadorSeleccion = new Polygon(
                0.0, 0.0,
                12.0, 0.0,
                6.0, 9.0
        );
        this.indicadorSeleccion.setFill(Color.rgb(56, 189, 248, 0.95));
        this.indicadorSeleccion.setStroke(Color.WHITE);
        this.indicadorSeleccion.setStrokeWidth(1.0);
        this.indicadorSeleccion.setMouseTransparent(true);
        this.indicadorSeleccion.setVisible(false);
        this.indicadorSeleccion.setTranslateY(-10);
        this.sonidoInicializando = new ReproductorSonido("/sonidos/mech/Initializing.wav");
        this.sonidoInicializando.vincularClickEnEscena(this);

        StackPane.setAlignment(this.indicadorSeleccion, Pos.TOP_CENTER);
        this.getChildren().add(this.indicadorSeleccion);
        actualizarEstado();
    }

    @Override
    public void ubicarEn(VistaTablero tablero, int columna, int fila) {
        super.ubicarEn(tablero, columna, fila);
        this.casillaActual = tablero.obtenerVistaEn(columna, fila);
    }

    public void seleccionar() {
        this.indicadorSeleccion.setVisible(true);
    }

    public void deseleccionar() {
        this.indicadorSeleccion.setVisible(false);
    }

    public Mech getMech() {
        return this.mech;
    }
}