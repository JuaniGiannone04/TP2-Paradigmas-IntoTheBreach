package edu.fiuba.algo3.modelo.partida;

public class Ganada implements EstadoPartida {

    @Override
    public EstadoPartida evaluar(int turnoCompletado, int energia,int cantidadDeMechs) {
        return this;
    }

    @Override
    public boolean permiteAvanzar() {
        return false;
    }

    @Override
    public boolean fueGanada() {
        return true;
    }

}