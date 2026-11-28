package edu.fiuba.algo3.vistas;

import edu.fiuba.algo3.modelo.unidad.Unidad;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.StackPane;


public abstract class VistaUnidad extends StackPane {

    protected final ImageView imagen;
    public boolean esSeleccionable() { return false; }
    public abstract Unidad obtenerUnidad();


    protected VistaUnidad(String ruta, int ancho) {
        Image fuente = new Image(getClass().getResource(ruta).toExternalForm());
        this.imagen = new ImageView(fuente);
        imagen.setFitWidth(ancho);
        imagen.setPreserveRatio(true);
        imagen.setSmooth(false);
        this.getChildren().add(imagen);

    }


}








