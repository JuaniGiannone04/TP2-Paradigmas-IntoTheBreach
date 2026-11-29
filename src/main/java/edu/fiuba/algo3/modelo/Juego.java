package edu.fiuba.algo3.modelo;

import edu.fiuba.algo3.modelo.partida.EstadoPartida;
import edu.fiuba.algo3.modelo.turno.Turno;
import edu.fiuba.algo3.modelo.ubicacion.Tablero;

public class Juego {
    private final Tablero tablero;
    private final RedElectrica redElectrica;
    private final Turno turno;
    private EstadoPartida estado;

    public Juego(Tablero tablero, RedElectrica redElectrica, Turno turno, EstadoPartida estado){
        this.tablero = tablero;
        this.redElectrica = redElectrica;
        this.turno = turno;
        this.estado = estado;
    }

    public Tablero getTablero() {
        return this.tablero;
    }

    public int getEnergiaRedElectrica() {
        return this.redElectrica.getEnergia();
    }

    public void avanzarTurno() {
        if (!estado.permiteAvanzar()) {
            throw new IllegalStateException("La partida ya terminó");
        }
        turno.avanzarTurno();
        estado = estado.evaluar(turno.ultimoTurnoCompletado(), redElectrica.getEnergia(), tablero.cantidadDeMechs());
    }

    public RedElectrica getRedElectrica() {
        return this.redElectrica;
    }

}