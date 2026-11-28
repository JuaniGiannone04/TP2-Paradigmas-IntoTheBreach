package edu.fiuba.algo3.controllers;


import edu.fiuba.algo3.vistas.VistaTablero;
import java.util.List;

public class ControladorTablero {
    private final VistaTablero vistaTablero;
    private final List<ControladorCasilla> controladores;

    public ControladorTablero(VistaTablero vistaTablero, List<ControladorCasilla> controladores) {
        this.vistaTablero = vistaTablero;
        this.controladores = controladores;
    }

    public void actualizar() {
        for (ControladorCasilla controlador : this.controladores) {
            controlador.actualizar();
        }
    }

    public VistaTablero getVista() {
        return this.vistaTablero;
    }
}
