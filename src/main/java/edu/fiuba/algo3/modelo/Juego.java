package edu.fiuba.algo3.modelo;

import edu.fiuba.algo3.modelo.partida.EstadoPartida;
import edu.fiuba.algo3.modelo.turno.Fase;
import edu.fiuba.algo3.modelo.turno.Turno;
import edu.fiuba.algo3.modelo.ubicacion.Tablero;

public class Juego {
    public static final int TOTAL_TURNOS = 5;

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
        verificarPartidaEnCurso();

        int turnoInicial = turno.obtenerNumero();

        while(partidaEnCurso() && turno.obtenerNumero() == turnoInicial){
            avanzarFase();
        }
    }

    public boolean fueGanada(){
        return estado.fueGanada();
    }

    public int cantidadVeksEliminados(){
        return tablero.cantidadDeVeksEliminados();
    }

    public Fase faseActual(){
        return turno.faseActual();
    }

    public int numeroTurno(){
        return turno.obtenerNumero();
    }

    public int totalTurnos() {
        return TOTAL_TURNOS;
    }

    public boolean partidaEnCurso(){
        return estado.permiteAvanzar();
    }

    private void verificarPartidaEnCurso(){
        if(!partidaEnCurso()){
            throw new IllegalStateException("La partida ya termino");
        }
    }

    public Fase avanzarFase(){
        verificarPartidaEnCurso();

        Fase faseEjecutada = turno.faseActual();
        int numero = turno.obtenerNumero();

        Fase siguiente = turno.avanzarFase();

        if(faseEjecutada.requiereEvaluarPartida()){
            estado = estado.evaluar(numero, redElectrica.getEnergia(), tablero.cantidadDeMechs() );
        }
        return siguiente;
    }

    public RedElectrica getRedElectrica() {
        return this.redElectrica;
    }

}