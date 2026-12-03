package edu.fiuba.algo3.controllers;

import edu.fiuba.algo3.modelo.turno.AtaqueAnunciado;
import edu.fiuba.algo3.modelo.ubicacion.Casilla;
import edu.fiuba.algo3.modelo.ubicacion.Celda;
import edu.fiuba.algo3.modelo.ubicacion.Tablero;
import edu.fiuba.algo3.vistas.VistaTablero;

import java.util.List;
import java.util.Map;
import java.util.Optional;

public class ControladorTablero {
    private final Tablero tablero;
    private final VistaTablero vistaTablero;
    private final Map<Casilla, ControladorCasilla> controladoresPorCasilla;
    private Casilla casillaSeleccionada;

    public ControladorTablero(Tablero tablero, VistaTablero vistaTablero, Map<Casilla, ControladorCasilla> controladoresPorCasilla) {
        this.tablero = tablero;
        this.vistaTablero = vistaTablero;
        this.controladoresPorCasilla = controladoresPorCasilla;

    }

    public void alHacerClickEn(Casilla casilla) {
        this.limpiarResaltados();

        if (casilla == this.casillaSeleccionada) {
            this.casillaSeleccionada = null;
            return;
        }

        List<Casilla> alcanzables = this.tablero.casillasAlcanzablesDesde(casilla);
        if (alcanzables.isEmpty()) {
            this.casillaSeleccionada = null;
            return;
        }

        this.casillaSeleccionada = casilla;
        this.controladoresPorCasilla.get(casilla).resaltarSeleccion();

        for (Casilla destino : alcanzables) {
            this.controladoresPorCasilla.get(destino).resaltarMovimiento();
        }
    }

    private void limpiarResaltados() {
        for (ControladorCasilla controlador : this.controladoresPorCasilla.values()) {
            controlador.quitarResaltado();
        }
    }

    public void actualizar() {
        for (ControladorCasilla controlador : this.controladoresPorCasilla.values()) {
            controlador.actualizar();
        }
    }

    public VistaTablero getVista() {
        return this.vistaTablero;
    }
    public void mostrarAtaquesAnunciados(List<AtaqueAnunciado> ataques) {
        for (ControladorCasilla controlador : controladoresPorCasilla.values()) {
            controlador.quitarResaltadoAtaque();
        }

        int orden = 1;
        for (AtaqueAnunciado ataque : ataques) {
            Celda objetivo = ataque.getCeldaObjetivo();
            ControladorCasilla controlador = this.controladoresPorCasilla.get(objetivo);
            if (controlador != null) {
                controlador.resaltarAtaque(orden);
                orden++;
            }
        }
    }

    public void mostrarEmergencia(Optional<Casilla> casillaEmergencia) {
        for (ControladorCasilla controlador : this.controladoresPorCasilla.values()) {
            controlador.quitarResaltadoEmergencia();
        }
        casillaEmergencia
                .map(this.controladoresPorCasilla::get)
                .ifPresent(ControladorCasilla::resaltarEmergencia);
    }
}