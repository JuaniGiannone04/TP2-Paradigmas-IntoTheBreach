package edu.fiuba.algo3.controllers;

import edu.fiuba.algo3.modelo.terreno.VisitanteTerreno;
import edu.fiuba.algo3.modelo.ubicacion.Casilla;
import edu.fiuba.algo3.vistas.VistaCasilla;

public class ControladorCasilla implements VisitanteTerreno {
    private final Casilla casilla;
    private final VistaCasilla vista;

    public ControladorCasilla(Casilla casilla, VistaCasilla vista) {
        this.casilla = casilla;
        this.vista = vista;
        this.actualizar();
    }

    public void conectarCon(ControladorTablero controladorTablero) {
        this.vista.setOnMouseClicked(evento -> controladorTablero.alHacerClickEn(this.casilla));
    }


    public void resaltarMovimiento() {
        this.vista.resaltarMovimiento();
    }

    public void resaltarSeleccion() {
        this.vista.resaltarSeleccion();
    }

    public void quitarResaltado() {
        this.vista.quitarResaltado();
    }

    public void quitarResaltadoAtaque() {
        this.vista.quitarResaltadoAtaque();
    }

    public void actualizar() {
        this.casilla.aceptarVisitanteTerreno(this);
    }

    @Override
    public void visitarSuelo() {
        this.vista.mostrarSuelo();
    }

    @Override
    public void visitarMontana() {
        this.vista.mostrarMontana();
    }

    @Override
    public void visitarEdificio() {
        this.vista.mostrarEdificio();
    }
    public void resaltarAtaque() {
        this.vista.resaltarAtaque();
    }

    public void resaltarAtaque(int orden) {
        this.vista.resaltarAtaque(orden);
    }

    public void resaltarEmergencia() {
        this.vista.resaltarEmergencia();
    }

    public void quitarResaltadoEmergencia() {
        this.vista.quitarResaltadoEmergencia();
    }
    @Override
    public void visitarAgua() {
        this.vista.mostrarAgua();
    }

    @Override
    public void visitarAcido() {
        this.vista.mostrarAcido();
    }
}