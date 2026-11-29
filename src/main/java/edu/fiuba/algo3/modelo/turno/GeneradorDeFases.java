package edu.fiuba.algo3.modelo.turno;

import java.util.ArrayList;
import java.util.List;

public class GeneradorDeFases {

    public List<Fase> generarFases(){
        List<Fase> fases = new ArrayList<>();
        AtaquesAnunciados ataques = new AtaquesAnunciados();
        Emergencia emergencia = new Emergencia();

        FaseVek faseVek = new FaseVek(ataques, emergencia);
        FaseJugador faseJugador = new FaseJugador(ataques, emergencia);
        FaseResolucion faseResolucion = new FaseResolucion(ataques, emergencia);
        FaseEmergencia faseEmergencia = new FaseEmergencia(emergencia);

        return List.of(faseVek, faseJugador, faseResolucion, faseEmergencia);
    }
}
