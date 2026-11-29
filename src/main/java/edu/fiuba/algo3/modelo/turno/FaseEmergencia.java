package edu.fiuba.algo3.modelo.turno;

public class FaseEmergencia implements Fase {

    private final Emergencia emergencia;

    public FaseEmergencia(Emergencia emergencia) {
        this.emergencia = emergencia;
    }

    @Override
    public void ejecutar(Turno turno) {
        emergencia.resolver();
    }
}