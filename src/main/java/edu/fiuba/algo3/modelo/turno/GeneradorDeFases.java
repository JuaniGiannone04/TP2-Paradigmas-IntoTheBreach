package edu.fiuba.algo3.modelo.turno;

import edu.fiuba.algo3.modelo.IA.IAVek;

import java.util.List;

public class GeneradorDeFases {

    private final IAVek ia;

    public GeneradorDeFases(){
        this(new IAVek());
    }

    public GeneradorDeFases(IAVek ia){
        this.ia = ia;
    }

    public List<Fase> generarFases(){
        AtaquesAnunciados ataques = new AtaquesAnunciados();
        Emergencia emergencia = new Emergencia();

        FaseVek faseVek = new FaseVek(ataques, emergencia, ia);
        FaseJugador faseJugador = new FaseJugador(ataques, emergencia);
        FaseResolucion faseResolucion = new FaseResolucion(ataques, emergencia);
        FaseEmergencia faseEmergencia = new FaseEmergencia(emergencia);

        return List.of(faseVek, faseJugador, faseResolucion, faseEmergencia);
    }
}
