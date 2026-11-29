package edu.fiuba.algo3.modelo.turno;

import edu.fiuba.algo3.modelo.unidad.Vek;

import java.util.Optional;

public class FaseEmergencia implements Fase {

    private final Emergencia emergencia;

    public FaseEmergencia(Emergencia emergencia) {
        this.emergencia = emergencia;
    }

    @Override
    public void ejecutar(Turno turno) {
        Optional<Vek> vekAparecido = emergencia.resolver();
        turno.tablero().ifPresent(tablero -> vekAparecido.ifPresent(tablero :: registrarVek));
    }
}