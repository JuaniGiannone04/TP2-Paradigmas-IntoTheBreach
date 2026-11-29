package edu.fiuba.algo3.modelo.turno;

import edu.fiuba.algo3.modelo.ubicacion.Casilla;
import edu.fiuba.algo3.modelo.unidad.Vek;

import java.util.Optional;

public class Emergencia {

    private Vek vekEmergente;
    private Casilla casillaMarcada;

    public void programar(Casilla casilla, Vek vek){
        if(this.casillaMarcada != null){
            throw new IllegalArgumentException("Ya se programo una emergencia");
        }

        if(casilla == null || vek == null){
            throw new IllegalArgumentException("Valores de entrada invalidos");
        }
        this.casillaMarcada = casilla;
        this.vekEmergente = vek;
    }

    public Optional<Casilla> casillaMarcada(){
        return Optional.ofNullable(this.casillaMarcada);
    }

    public void resolver(){
        if(casillaMarcada != null){
            if(casillaMarcada.estaOcupada()){
                casillaMarcada.getUnidad().recibirDanio(1);
            } else {
                casillaMarcada.colocarUnidad(vekEmergente);
            }
        }
        casillaMarcada = null;
        vekEmergente = null;
    }



}
