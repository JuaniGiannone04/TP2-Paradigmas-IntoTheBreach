package edu.fiuba.algo3.vistas;

import edu.fiuba.algo3.modelo.unidad.Mech;
import edu.fiuba.algo3.modelo.unidad.Unidad;
import javafx.scene.Cursor;



public class VistaMech extends VistaUnidad {
    private Mech mech;

    @Override
    public boolean esSeleccionable() { return true; }

    @Override
    public Unidad obtenerUnidad() {
        return this.mech;
    }


    public VistaMech(TipoDeMech tipo,Mech mech) {
        super(tipo.ruta(), tipo.ancho());
        this.setCursor(Cursor.HAND);
        this.mech = mech;
    }

    public void ubicarEn(VistaTablero tablero, int columna, int fila) {
        VistaCasilla vistaCasilla = tablero.obtenerVistaEn(columna, fila);
        vistaCasilla.getCasilla().colocarUnidad(this.mech);
        vistaCasilla.ponerUnidad(this);
    }


    public void seleccionar() {
        this.setStyle("-fx-border-color: #7dd3fc; -fx-border-width: 3;");
    }

    public void deseleccionar() {
        this.setStyle("");
    }

    public Mech getMech() {
        return this.mech;
    }

}