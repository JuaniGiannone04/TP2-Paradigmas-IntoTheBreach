package edu.fiuba.algo3.modelo.turno;

import edu.fiuba.algo3.modelo.ubicacion.Casilla;
import edu.fiuba.algo3.modelo.ubicacion.Celda;
import edu.fiuba.algo3.modelo.ubicacion.Direccion;
import edu.fiuba.algo3.modelo.unidad.Mech;

import java.util.*;

public class FaseJugador implements Fase {

    private final AtaquesAnunciados ataquesAnunciados;
    private final Emergencia emergencia;
    private final Map<Mech, MovimientoEjecutado> movimientos;
    private final List<Mech> mechsQueAtacaron;
    private boolean deshacerDisponible = true;


    public FaseJugador(AtaquesAnunciados ataquesAnunciados, Emergencia emergencia, Map<Mech, MovimientoEjecutado> movimientos, List<Mech> mechsQueAtacaron) {
        this.ataquesAnunciados = ataquesAnunciados;
        this.emergencia = emergencia;
        this.movimientos = movimientos;
        this.mechsQueAtacaron = mechsQueAtacaron;
    }

    @Override
    public void ejecutar(Turno turno) {}

    public void reiniciar(){
        for(Mech mech: movimientos.keySet()){
            mech.reiniciarPasos();
        }

        movimientos.clear();
        mechsQueAtacaron.clear();
        deshacerDisponible = true;
    }

    public List<AtaqueAnunciado> obtenerAtaquesAnunciados() {
        return ataquesAnunciados.obtenerAtaques();
    }

    public Optional<Casilla> obtenerCasillaMarcada() {
        return emergencia.casillaMarcada();
    }

    public void moverMech(Mech mech, Casilla origen, List<Direccion> camino) {
        if (mechsQueAtacaron.contains(mech)) {
            throw new IllegalStateException("El Mech ya atacó en este turno");
        }
        if (movimientos.containsKey(mech)) {
            throw new IllegalStateException("El Mech ya se movió en este turno");
        }

        MovimientoEjecutado movimiento = new MovimientoEjecutado(mech, origen);
        movimiento.ejecutar(camino);
        movimientos.put(mech, movimiento);
    }

    public void deshacerMovimiento(Mech mech) {
        if (mechsQueAtacaron.contains(mech)) {
            throw new IllegalStateException("No se puede deshacer un movimiento después de atacar");
        }

        if (!deshacerDisponible) {
            throw new IllegalStateException("Solo se puede deshacer un movimiento por turno");
        }

        MovimientoEjecutado movimiento = movimientos.get(mech);

        if (movimiento == null) {
            throw new IllegalStateException("El Mech no tiene un movimiento para deshacer");
        }

        movimiento.deshacer();
        movimientos.remove(mech);
        deshacerDisponible = false;
    }

    public void atacarConMech(Mech mech, Casilla origen, Celda destino) {
        if(!origen.contieneUnidad(mech)){
            throw new IllegalStateException("El mech seleccionado no esta en la casilla origen");
        }

        if (mechsQueAtacaron.contains(mech)) {
            throw new IllegalStateException("El Mech ya atacó en este turno");
        }

        mech.atacar(origen, destino);
        mechsQueAtacaron.add(mech);
    }

    public boolean puedeMover(Mech mech) {
        return mech.getVidaActual() > 0 && !movimientos.containsKey(mech) && !mechsQueAtacaron.contains(mech);
    }

    public boolean deshacerDisponible() {
        return deshacerDisponible;
    }

    public boolean puedeDeshacerMovimiento(Mech mech){
        MovimientoEjecutado movimiento = movimientos.get(mech);

        return deshacerDisponible && movimiento != null && !mechsQueAtacaron.contains(mech) && movimiento.puedeDeshacerse();
    }
}