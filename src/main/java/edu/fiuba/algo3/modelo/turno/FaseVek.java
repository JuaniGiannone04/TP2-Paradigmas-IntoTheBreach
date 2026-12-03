package edu.fiuba.algo3.modelo.turno;


import edu.fiuba.algo3.modelo.ubicacion.Casilla;
import edu.fiuba.algo3.modelo.ubicacion.Direccion;
import edu.fiuba.algo3.modelo.ubicacion.Tablero;
import edu.fiuba.algo3.modelo.unidad.Vek;
import edu.fiuba.algo3.modelo.IA.IAVek;
import edu.fiuba.algo3.modelo.IA.DecisionVek;

public class FaseVek implements Fase {

    private final AtaquesAnunciados ataquesAnunciados;
    private final Emergencia emergencia;
    private final IAVek ia;


    public FaseVek(AtaquesAnunciados ataquesAnunciados, Emergencia emergencia, IAVek ia) {
        this.ataquesAnunciados = ataquesAnunciados;
        this.emergencia = emergencia;
        this.ia = ia;
    }

    public void ejecutar(Turno turno){
        turno.tablero().ifPresent(this :: ejecutarIA);
        emergencia.programarSiguiente();
    }

    public void registrarAtaque(AtaqueAnunciado ataque){
        ataquesAnunciados.registrar(ataque);
    }

    public void programarEmergencia(Casilla casilla, Vek vek){
        emergencia.programar(casilla, vek);
    }

    private void ejecutarIA(Tablero tablero) {
        for (Vek vek : tablero.obtenerVeks()) {
            DecisionVek decision = ia.decidir(tablero,vek);
            ejecutarDecision(vek, decision);
        }

    }

    private void ejecutarDecision(Vek vek, DecisionVek decision) {
        if(decision == null){
            return;
        }

        Casilla origen = vek.getCasillaActual();
        Casilla destino = decision.getDestino();

        if(origen != destino){
            vek.moverse(origen, destino);
        }

        Direccion direccionAtaque = decision.getDireccionAtaque();

        if(vek.getVidaActual() > 0 && direccionAtaque != null){
            registrarAtaque(new AtaqueAnunciado(vek, direccionAtaque));
        }
    }
}


