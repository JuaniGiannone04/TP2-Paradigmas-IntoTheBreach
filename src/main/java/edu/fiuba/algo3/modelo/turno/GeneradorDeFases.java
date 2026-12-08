package edu.fiuba.algo3.modelo.turno;

import edu.fiuba.algo3.modelo.IA.IAVek;
import edu.fiuba.algo3.modelo.unidad.Mech;

import java.util.ArrayList;
import java.util.HashMap;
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
        return this.generarFases(new Emergencia());
    }

    public List<Fase> generarFases(Emergencia emergencia){
        AtaquesAnunciados ataques = new AtaquesAnunciados(new ArrayList<>());

        FaseVek faseVek = new FaseVek(ataques, emergencia, ia);
        FaseJugador faseJugador = new FaseJugador(ataques, emergencia, new HashMap<>(), new ArrayList<>() {
        });
        FaseResolucion faseResolucion = new FaseResolucion(ataques, emergencia);
        FaseEmergencia faseEmergencia = new FaseEmergencia(emergencia);

        return List.of(faseVek, faseJugador, faseResolucion, faseEmergencia);
    }
}
