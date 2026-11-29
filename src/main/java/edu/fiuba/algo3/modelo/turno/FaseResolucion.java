package edu.fiuba.algo3.modelo.turno;


public class FaseResolucion implements Fase {

    private final AtaquesAnunciados ataquesAnunciados;
    private final Emergencia emergencia;

    public FaseResolucion(AtaquesAnunciados ataquesAnunciados, Emergencia emergencia) {
        this.ataquesAnunciados = ataquesAnunciados;
        this.emergencia = emergencia;
    }

    @Override
    public boolean requiereEvaluarPartida(){
        return true;
    }

    @Override
    public void ejecutar(Turno turno) {
        ataquesAnunciados.resolver();;
    }

}