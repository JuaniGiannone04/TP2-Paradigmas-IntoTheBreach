package edu.fiuba.algo3.controllers;

import edu.fiuba.algo3.modelo.Juego;
import edu.fiuba.algo3.vistas.VistaMensaje;
import edu.fiuba.algo3.vistas.VistaPartida;
import javafx.scene.control.Button;

import java.util.Optional;

public class ControladorTurnos {

    private final Juego juego;
    private final VistaPartida vistaPartida;
    private final ControladorTablero controladorTablero;
    private final ControladorDeMovimiento controladorDeMovimiento;
    private final Button botonTerminarTurno;
    private final VistaMensaje mensaje;

    public ControladorTurnos(Juego juego,
                             VistaPartida vistaPartida,
                             ControladorTablero controladorTablero,
                             ControladorDeMovimiento controladorDeMovimiento,
                             Button botonTerminarTurno,
                             VistaMensaje mensaje) {
        this.juego = juego;
        this.vistaPartida = vistaPartida;
        this.controladorTablero = controladorTablero;
        this.controladorDeMovimiento = controladorDeMovimiento;
        this.botonTerminarTurno = botonTerminarTurno;
        this.mensaje = mensaje;

        this.botonTerminarTurno.setOnAction(evento -> terminarTurno());
    }

    public void terminarTurno() {
        if (!juego.partidaEnCurso()) {
            botonTerminarTurno.setDisable(true);
            return;
        }

        controladorDeMovimiento.limpiarSeleccion();

        try {
            juego.avanzarTurno();
            if (juego.partidaEnCurso()) {
                juego.avanzarFase();
            }
        } catch (RuntimeException error) {
            error.printStackTrace(System.err);
            mensaje.mostrar("No se pudo avanzar el turno");
            return;
        }

        sincronizarVista();

        if (!juego.partidaEnCurso()) {
            botonTerminarTurno.setDisable(true);
            if (juego.fueGanada()) {
                mensaje.mostrar("¡Victoria! Misión completada.");
            } else {
                mensaje.mostrar("Derrota: la misión ha fracasado.");
            }
            return;
        }

        mensaje.mostrar("Turno " + juego.numeroTurno() + " - Fase del Jugador");
    }

    private void sincronizarVista() {
        vistaPartida.actualizarUnidades();
        vistaPartida.actualizarHUD();
        controladorTablero.actualizar();
        controladorTablero.mostrarAtaquesAnunciados(
                vistaPartida.getFaseJugador().obtenerAtaquesAnunciados()
        );
        controladorTablero.mostrarEmergencia(
                juego.partidaEnCurso() ? vistaPartida.getFaseJugador().obtenerCasillaMarcada() : Optional.empty()
        );
    }
}
