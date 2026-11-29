package edu.fiuba.algo3.modelo.turno;

import edu.fiuba.algo3.modelo.ubicacion.Casilla;
import edu.fiuba.algo3.modelo.ubicacion.Direccion;
import edu.fiuba.algo3.modelo.unidad.EstadoSalud;
import edu.fiuba.algo3.modelo.unidad.Mech;

import java.util.List;

public class MovimientoEjecutado {

    private final Mech mech;
    private final Casilla origen;
    private Casilla destino;
    private final int pasosAnteriores;
    private final EstadoSalud estadoAnterior;

    public MovimientoEjecutado(Mech mech, Casilla origen) {
        this.mech = mech;
        this.origen = origen;
        this.estadoAnterior = mech.obtenerEstadoSalud();
        this.pasosAnteriores = mech.guardarPasos();
    }

    public void ejecutar(List<Direccion> camino) {
        if (!origen.contieneUnidad(mech)){
            throw new IllegalStateException("El Mech indicado no está en la casilla de origen");
        }
        this.destino = origen.moverUnidadPor(camino);
    }

    public void deshacer() {
        if(!destino.contieneUnidad(mech)){
            throw new IllegalStateException("El Mech ya no ocupa la casilla de destino");
        }

        destino.moverUnidadHacia(origen);
        mech.restaurarEstadoSalud(estadoAnterior);
        mech.restaurarPasos(pasosAnteriores);
    }

    public boolean puedeDeshacerse() {
        return destino != null && destino.contieneUnidad(mech) && origen.puedeSerOcupadaPor(mech);
    }

}