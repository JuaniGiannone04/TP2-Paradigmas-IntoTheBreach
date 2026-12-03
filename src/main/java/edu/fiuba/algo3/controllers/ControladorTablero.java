package edu.fiuba.algo3.controllers;

import edu.fiuba.algo3.modelo.turno.AtaqueAnunciado;
import edu.fiuba.algo3.modelo.ubicacion.Casilla;
import edu.fiuba.algo3.modelo.ubicacion.Celda;
import edu.fiuba.algo3.vistas.VistaTablero;

import java.util.List;
import java.util.Map;
import java.util.Optional;

public class ControladorTablero {
    private final VistaTablero vistaTablero;
    private final Map<Casilla, ControladorCasilla> controladoresPorCasilla;

    public ControladorTablero(VistaTablero vistaTablero, Map<Casilla, ControladorCasilla> controladoresPorCasilla) {
        this.vistaTablero = vistaTablero;
        this.controladoresPorCasilla = controladoresPorCasilla;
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