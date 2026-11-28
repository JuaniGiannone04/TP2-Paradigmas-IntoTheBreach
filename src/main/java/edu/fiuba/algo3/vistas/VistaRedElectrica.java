package edu.fiuba.algo3.vistas;

import edu.fiuba.algo3.modelo.RedElectrica;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;

public class VistaRedElectrica extends VBox {
    private final RedElectrica redElectrica;
    private final Label label;
    private final HBox red;

    public VistaRedElectrica(RedElectrica redElectrica) {
        super();
        this.redElectrica = redElectrica;
        this.label = new Label();
        this.red = new HBox(5);

        this.getChildren().addAll(label, red);

        actualizar();

    }

        public void actualizar() {
            int energiaActual = redElectrica.getEnergia();
            int energiaMaxima = redElectrica.getEnergiaMaxima();

            label.setText(String.format("Red Eléctrica (%d/%d)", energiaActual, energiaMaxima));

            red.getChildren().clear();

            for (int i = 0; i < energiaMaxima; i++) {
                Rectangle rectangulo = new Rectangle(30, 20);

                if (i < energiaActual) {
                    rectangulo.setFill(Color.YELLOW);
                } else {
                    rectangulo.setFill(Color.GRAY);
                }

                red.getChildren().add(rectangulo);
            }
        }
}
