package edu.fiuba.algo3.vistas;

import edu.fiuba.algo3.modelo.Juego;
import edu.fiuba.algo3.modelo.arma.Artilleria;
import edu.fiuba.algo3.modelo.arma.Canion;
import edu.fiuba.algo3.modelo.arma.Punio;
import edu.fiuba.algo3.modelo.turno.FaseJugador;
import edu.fiuba.algo3.modelo.unidad.Mech;
import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.util.ArrayList;

public class App extends Application {

    @Override
    public void start(Stage stage) {
        Juego juego = new Juego();
        GeneradorVistaTablero generadorVista = new GeneradorVistaTablero();
        VistaTablero vistaTablero = generadorVista.generar(juego.getTablero());


        Mech mechPunio = new Mech(new Punio(), 5);
        Mech mechArtilleria = new Mech(new Artilleria(), 5);
        Mech mechCanion = new Mech(new Canion(), 5);

        new VistaMech(TipoDeMech.PUNIO, mechPunio).ubicarEn(vistaTablero, 1, 5);
        new VistaMech(TipoDeMech.ARTILLERIA, mechArtilleria).ubicarEn(vistaTablero, 4, 4);
        new VistaMech(TipoDeMech.CANION, mechCanion).ubicarEn(vistaTablero, 7, 4);

        vistaTablero.colocar(new VistaVek(TipoDeVek.SALTADOR), 2, 3);
        vistaTablero.colocar(new VistaVek(TipoDeVek.LUCIERNAGA), 3, 4);
        vistaTablero.colocar(new VistaVek(TipoDeVek.AVISPON), 5, 5);

        Button botonDeshacer = new Button("↩ Deshacer");
        botonDeshacer.setStyle(
                "-fx-background-color: #1e3a8a;" +
                        "-fx-text-fill: #7dd3fc;" +
                        "-fx-font-weight: bold;" +
                        "-fx-background-radius: 6;");

        VistaMensaje mensaje = new VistaMensaje();
        FaseJugador faseJugador = new FaseJugador(new ArrayList<>());

        ControladorDeMovimiento controladorMovimiento = new ControladorDeMovimiento(
                vistaTablero,
                faseJugador,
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