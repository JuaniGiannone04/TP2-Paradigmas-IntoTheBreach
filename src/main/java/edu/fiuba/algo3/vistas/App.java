package edu.fiuba.algo3.vistas;

import edu.fiuba.algo3.controllers.ControladorDeMovimiento;
import edu.fiuba.algo3.controllers.ControladorTablero;
import edu.fiuba.algo3.controllers.ControladorTurnos;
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
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;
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
        VistaEstadoTurno vistaEstadoTurno = new VistaEstadoTurno(juego);
        VistaFinPartida vistaFinPartida = new VistaFinPartida();
        VistaPartida vistaPartida = new VistaPartida(
                juego, vistaTablero, vistaRed, vistaEdificios, vistaEstadoTurno, vistaFinPartida
        );
        controladorTablero.mostrarAtaquesAnunciados(
                vistaPartida.getFaseJugador().obtenerAtaquesAnunciados()
        );
        controladorTablero.mostrarEmergencia(
                vistaPartida.getFaseJugador().obtenerCasillaMarcada()
        );

        Button botonDeshacer = new Button("↩ Deshacer");
        botonDeshacer.setStyle("-fx-background-color: #1e3a8a;" + "-fx-text-fill: #7dd3fc;" +
                        "-fx-font-weight: bold;" +
                        "-fx-background-radius: 6;");

        ToggleButton botonAtacar = new ToggleButton("Atacar");

        Button botonTerminarTurno = new Button("Terminar Turno");
        botonTerminarTurno.setStyle(
                "-fx-background-color: #b45309;" +
                "-fx-text-fill: #ffffff;" +
                "-fx-font-weight: bold;" +
                "-fx-background-radius: 6;" +
                "-fx-padding: 6 14 6 14;");

        VistaMensaje mensaje = new VistaMensaje();
        ControladorDeMovimiento controladorDeMovimiento = new ControladorDeMovimiento(
                vistaTablero,
                juego.getTablero(),
                vistaPartida,
                botonDeshacer,
                mensaje,
                botonAtacar,
                controladorTablero
        );

        new ControladorTurnos(
                juego,
                vistaPartida,
                controladorTablero,
                controladorDeMovimiento,
                botonTerminarTurno,
                mensaje
        );

        HBox barraHUD = new HBox(24, vistaRed, vistaEdificios, vistaEstadoTurno);
        barraHUD.setAlignment(Pos.CENTER);

        HBox panelControles = new HBox(12, botonDeshacer, botonAtacar, botonTerminarTurno);
        panelControles.setAlignment(Pos.CENTER);

        VBox contenidoPrincipal = new VBox(10, barraHUD, vistaTablero, mensaje, panelControles);
        contenidoPrincipal.setPadding(new Insets(15, 20, 15, 20));
        contenidoPrincipal.setAlignment(Pos.CENTER);

        StackPane raiz = new StackPane(contenidoPrincipal, vistaFinPartida);

        Scene scene = new Scene(raiz, 860, 820);
        stage.setTitle("Into the Breach - Tablero");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }

}