package edu.fiuba.algo3.vistas;


import edu.fiuba.algo3.modelo.unidad.Unidad;
import edu.fiuba.algo3.modelo.unidad.Vek;
import javafx.animation.Animation;
import javafx.animation.TranslateTransition;
import javafx.util.Duration;

public class VistaVek extends VistaUnidad {

    private Unidad vek;

    @Override
    public boolean esSeleccionable() { return false; }

    @Override
    public Unidad obtenerUnidad() {
        return this.vek;
    }

    public VistaVek(TipoDeVek tipo, Vek vek) {
        super(tipo.ruta(), tipo.ancho(), tipo.rx(), tipo.ry(), tipo.rw(), tipo.rh());
        this.vek = vek;
        if (tipo.seAnimaEnReposo()) {
            animarEnReposo();
        }
        actualizarEstado();
    }

    private void animarEnReposo() {
        TranslateTransition balanceo = new TranslateTransition(Duration.millis(700), imagen);
        balanceo.setByY(-3);
        balanceo.setAutoReverse(true);
        balanceo.setCycleCount(Animation.INDEFINITE);
        balanceo.play();
    }
}



