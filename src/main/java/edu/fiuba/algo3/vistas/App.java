package edu.fiuba.algo3.vistas;

import edu.fiuba.algo3.controllers.ControladorDeMovimiento;
import edu.fiuba.algo3.controllers.ControladorTablero;
import edu.fiuba.algo3.modelo.GeneradorDeJuego;
import edu.fiuba.algo3.modelo.GeneradorDeTablero;
import edu.fiuba.algo3.modelo.Juego;
import edu.fiuba.algo3.modelo.turno.GeneradorDeFases;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ToggleButton;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;


public class App extends Application {

    @Override
    public void start(Stage stage) {

        GeneradorDeJuego generador = new GeneradorDeJuego(new GeneradorDeTablero(), new GeneradorDeFases());
        Juego juego = generador.crearJuego();


        ControladorTablero controladorTablero = new GeneradorVistaTablero().generar(juego.getTablero());
        VistaTablero vistaTablero = controladorTablero.getVista();
        VistaRedElectrica vistaRed = new VistaRedElectrica(juego.getRedElectrica());
        VistaContadorEdificios vistaEdificios = new VistaContadorEdificios(juego.getTablero());
        VistaPartida vistaPartida = new VistaPartida(juego, vistaTablero);
        controladorTablero.mostrarAtaquesAnunciados(
                vistaPartida.getFaseJugador().obtenerAtaquesAnunciados()
        );

        Button botonDeshacer = new Button("↩ Deshacer");
        botonDeshacer.setStyle("-fx-background-color: #1e3a8a;" + "-fx-text-fill: #7dd3fc;" +
                        "-fx-font-weight: bold;" +
                        "-fx-background-radius: 6;");

        ToggleButton botonAtacar = new ToggleButton("Atacar");



        VistaMensaje mensaje = new VistaMensaje();
        new ControladorDeMovimiento(
                vistaTablero,
                juego.getTablero(),
                vistaPartida,
                botonDeshacer,
                mensaje,
                botonAtacar,
                controladorTablero

        );
        VBox raiz = new VBox(10, vistaRed, vistaEdificios, vistaTablero, mensaje, botonDeshacer, botonAtacar);
        raiz.setPadding(new Insets(15, 20, 15, 20));
        raiz.setAlignment(Pos.CENTER);

        Scene scene = new Scene(raiz, 800, 800);
        stage.setTitle("Into the Breach - Tablero");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }

}