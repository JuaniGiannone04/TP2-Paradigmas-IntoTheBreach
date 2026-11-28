package edu.fiuba.algo3.vistas;

import edu.fiuba.algo3.modelo.ubicacion.Tablero;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

public class VistaContadorEdificios extends VBox {
    private final Tablero tablero;
    private final Label label;
    private final HBox edif;
    private final Image imagenSano;
    private final Image imagenDestruido;

    public VistaContadorEdificios(Tablero tablero) {
        super();

        this.tablero = tablero;
        this.label = new Label();
        this.edif = new HBox(5);

        this.imagenSano = new Image(getClass().getResourceAsStream("/imagenes/Edificio.png"));

        this.imagenDestruido = new Image(getClass().getResourceAsStream("/imagenes/EdificioDestruido.png"));

        this.getChildren().addAll(label, edif);

        actualizar();
    }

    public void actualizar() {
        int edificiosTotales = tablero.cantidadInicialDeEdificios();
        int edificiosDisponibles = tablero.cantidadDeEdificios();

        label.setText(String.format("Edificios (%d/%d)", edificiosDisponibles, edificiosTotales));

        edif.getChildren().clear();

        for (int i = 0; i < edificiosTotales; i++) {
            ImageView edificio;

            if (i < edificiosDisponibles) {
                edificio = new ImageView(imagenSano);
            } else {
                edificio = new ImageView(imagenDestruido);
            }

            edificio.setFitWidth(40);
            edificio.setFitHeight(40);
            edificio.setPreserveRatio(true);

            edif.getChildren().add(edificio);
        }
    }
}