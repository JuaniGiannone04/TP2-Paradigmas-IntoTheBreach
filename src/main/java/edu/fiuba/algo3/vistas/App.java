package edu.fiuba.algo3.vistas;

import edu.fiuba.algo3.controllers.ControladorTablero;
import edu.fiuba.algo3.modelo.GeneradorDeJuego;
import edu.fiuba.algo3.modelo.GeneradorDeTablero;
import edu.fiuba.algo3.modelo.Juego;
import edu.fiuba.algo3.modelo.arma.Punio;
import edu.fiuba.algo3.modelo.turno.GeneradorDeFases;
import edu.fiuba.algo3.modelo.ubicacion.Casilla;
import edu.fiuba.algo3.modelo.unidad.Mech;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class App extends Application {

    @Override
    public void start(Stage stage) {
        GeneradorDeJuego generador = new GeneradorDeJuego(new GeneradorDeTablero(), new GeneradorDeFases());
        Juego juego = generador.crearJuego();

        Casilla casillaPrueba = juego.getTablero().obtenerCasillas().get(35);
        casillaPrueba.colocarUnidad(new Mech(new Punio(), 3));

        GeneradorVistaTablero generadorVista = new GeneradorVistaTablero();
        ControladorTablero controladorTablero = generadorVista.generar(juego.getTablero());

        Scene scene = new Scene(new StackPane(controladorTablero.getVista()), 800, 650);
        stage.setTitle("Into the Breach - Tablero");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}