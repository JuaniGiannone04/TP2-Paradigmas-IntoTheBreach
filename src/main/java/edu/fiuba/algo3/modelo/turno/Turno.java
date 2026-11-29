package edu.fiuba.algo3.modelo.turno;


import edu.fiuba.algo3.modelo.ubicacion.Tablero;

import java.util.List;
import java.util.Optional;

public class Turno {

    private int numero = 1;
    private int indiceFase = 0;
    private int ultimoTurnoCompletado = 0;

    private List<Fase> fases;
    private Optional<Tablero> tablero;

    public Turno(){
        this(Optional.empty(), new GeneradorDeFases().generarFases());
    }

    public Turno(Tablero tablero) {
        this(tablero, new GeneradorDeFases().generarFases());
    }

    public Turno(Tablero tablero,List<Fase> fases){
        this(Optional.of(tablero), fases);
    }

    private Turno(Optional<Tablero> tablero, List<Fase> fases){
        this.tablero = tablero;
        this.fases = fases;
    }

    public Fase faseActual() {
        return fases.get(indiceFase);
    }

    public Fase avanzarFase() {
        faseActual().ejecutar(this);

        indiceFase++;

        if(indiceFase >= fases.size()){
            terminarTurno();
        }

        return faseActual();
    }

    public void avanzarTurno() {
        int turnoInicial = numero;
        while (numero == turnoInicial) {
            avanzarFase();
        }
    }

    public int ultimoTurnoCompletado() {
        return ultimoTurnoCompletado;
    }

    public int obtenerNumero() {
        return numero;
    }

    void terminarTurno() {
        for(Fase fase : fases){
            fase.reiniciar();
        }

        ultimoTurnoCompletado = numero;
        numero++;
        indiceFase = 0;
    }

    public Optional<Tablero> tablero() {
        return tablero;
    }

}