package edu.fiuba.algo3.vistas;

import edu.fiuba.algo3.controllers.ControladorDeMovimiento;
import edu.fiuba.algo3.controllers.ControladorTablero;
import edu.fiuba.algo3.modelo.Juego;
import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;


public class App extends Application {

    @Override
    public void start(Stage stage) {
        Juego juego = new Juego();
        ControladorTablero controladorTablero = new GeneradorVistaTablero().generar(juego.getTablero());
        VistaTablero vistaTablero = controladorTablero.getVista();
        VistaPartida vistaPartida = new VistaPartida(juego.getTablero(), vistaTablero);
        controladorTablero.mostrarAtaquesAnunciados(
                vistaPartida.getFaseJugador().getAtaquesAnunciados()
        );

        Button botonDeshacer = new Button("↩ Deshacer");
        botonDeshacer.setStyle("-fx-background-color: #1e3a8a;" + "-fx-text-fill: #7dd3fc;" +
                        "-fx-font-weight: bold;" +
                        "-fx-background-radius: 6;");

        VistaMensaje mensaje = new VistaMensaje();
        new ControladorDeMovimiento(
                vistaTablero,
                juego.getTablero(),
                vistaPartida.getFaseJugador(),
                botonDeshacer,
                mensaje
        );
        VBox raiz = new VBox(10, vistaTablero, mensaje, botonDeshacer);
        raiz.setAlignment(Pos.CENTER);

        Scene scene = new Scene(raiz, 800, 650);
        stage.setTitle("Into the Breach - Tablero");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }

}