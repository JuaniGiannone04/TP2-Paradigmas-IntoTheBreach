package edu.fiuba.algo3.vistas;

import edu.fiuba.algo3.modelo.Juego;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class App extends Application {

    @Override
    public void start(Stage stage) {
        Juego juego = new Juego();

        GeneradorVistaTablero generadorVista =
                new GeneradorVistaTablero();

        VistaTablero vistaTablero =
                generadorVista.generar(juego.getTablero());

        VistaRedElectrica vistaRed =
                new VistaRedElectrica(juego.getRedElectrica());

        VistaContadorEdificios vistaEdificios =
                new VistaContadorEdificios(juego.getTablero());

        VBox indicadores = new VBox(10, vistaRed, vistaEdificios);

        BorderPane contenedor = new BorderPane();

        contenedor.setTop(indicadores);
        contenedor.setCenter(vistaTablero);

        Scene scene = new Scene(contenedor, 800, 650);

        stage.setTitle("Into the Breach - Tablero");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}

//RECORDAR QUE TUVE QUE CAMBIAR LA VERSION DE JAVAFX DEL POML PARA QUE ME COMPILE.