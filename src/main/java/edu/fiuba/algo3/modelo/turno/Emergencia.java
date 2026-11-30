package edu.fiuba.algo3.modelo.turno;

import edu.fiuba.algo3.modelo.ubicacion.Casilla;
import edu.fiuba.algo3.modelo.unidad.Vek;

import java.util.ArrayDeque;
import java.util.List;
import java.util.Optional;
import java.util.Queue;

public class Emergencia {

    private final Queue<AparicionVek> pendientes;
    private AparicionVek aparicionActual;

    public Emergencia() {
        this(List.of());
    }

    public Emergencia(List<AparicionVek> apariciones) {
        this.pendientes = new ArrayDeque<>(apariciones);
    }

    public void programar(Casilla casilla, Vek vek) {
        if(aparicionActual != null) {
            throw new IllegalStateException("Ya se programo una emergencia");
        }

        if(casilla == null || vek == null){
            throw new IllegalArgumentException("Valores de entrada invalidos");
        }
        aparicionActual = new AparicionVek(casilla, vek);
    }

    public void programarSiguiente(){
        if(aparicionActual == null) {
            aparicionActual = pendientes.poll();
        }
    }

    public Optional<Casilla> casillaMarcada(){
        return Optional.ofNullable(aparicionActual).map(AparicionVek::casillaMarcada);
    }

    public Optional<Vek> resolver(){
        if(aparicionActual == null) {
            return Optional.empty();
        }
        Optional<Vek> aparecido = aparicionActual.resolver();
        aparicionActual = null;
        return aparecido;
    }

}
