package edu.fiuba.algo3.modelo.turno;

public interface Fase {

    void ejecutar(Turno turno);

    default void reiniciar(){}

    default boolean requiereEvaluarPartida(){
        return false;
    }
}