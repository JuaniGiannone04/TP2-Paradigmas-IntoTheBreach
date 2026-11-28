package edu.fiuba.algo3.vistas;


import edu.fiuba.algo3.modelo.unidad.Unidad;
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

    public VistaVek(TipoDeVek tipo) {
        super(tipo.ruta(), tipo.ancho());
        if (tipo.seAnimaEnReposo()) {
            animarEnReposo();
        }
    }

    private void animarEnReposo() {
        TranslateTransition balanceo = new TranslateTransition(Duration.millis(700), imagen);
        balanceo.setByY(-4);
        balanceo.setAutoReverse(true);
        balanceo.setCycleCount(Animation.INDEFINITE);
        balanceo.play();
    }
}




