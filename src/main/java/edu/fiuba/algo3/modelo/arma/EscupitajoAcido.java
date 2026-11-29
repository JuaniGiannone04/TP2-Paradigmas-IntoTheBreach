package edu.fiuba.algo3.modelo.arma;

import edu.fiuba.algo3.modelo.ubicacion.Casilla;
import edu.fiuba.algo3.modelo.ubicacion.Celda;
import edu.fiuba.algo3.modelo.ubicacion.Direccion;

public class EscupitajoAcido implements Arma {
    private static final int DANIO = 1;

    @Override
    public void atacar(Celda origen, Celda destino) {
        Direccion direccion = origen.direccionHacia(destino);
        origen.propagar(direccion, new ProyectilContaminante(direccion, DANIO));
    }

    @Override
    public boolean esObjetivoValido(Casilla origen, Casilla destino) {
        for(Direccion direccion : Direccion.values()){
            if(origen.vecinaAl(direccion).primerBloqueoEn(direccion).orElse(null) == destino){
                return true;
            }
        }
        return false;
    }
}