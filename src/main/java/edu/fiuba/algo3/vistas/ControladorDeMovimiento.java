package edu.fiuba.algo3.vistas;

import edu.fiuba.algo3.modelo.turno.FaseJugador;
import edu.fiuba.algo3.modelo.unidad.Mech;
import edu.fiuba.algo3.modelo.unidad.Unidad;
import javafx.scene.control.Button;

import java.util.HashMap;
import java.util.Map;

public class ControladorDeMovimiento {

    private final FaseJugador faseJugador;
    private final Map<VistaMech, VistaCasilla> casillasAnteriores = new HashMap<>();
    private final Button botonDeshacer;
    private final VistaMensaje mensaje;

    private VistaCasilla origen;
    private VistaMech mechSeleccionado;

    public ControladorDeMovimiento(
            VistaTablero tablero,
            FaseJugador faseJugador,
            Button botonDeshacer,
            VistaMensaje mensaje
    ) {
        this.faseJugador = faseJugador;
        this.mensaje = mensaje;
        this.botonDeshacer = botonDeshacer;
        this.botonDeshacer.setVisible(false);
        this.botonDeshacer.setOnAction(e -> deshacer());
        tablero.alClickearCasillas(this::alClickear);
    }

    private void alClickear(VistaCasilla casilla) {
        VistaUnidad unidad = casilla.getVistaUnidad();

        if (unidad == null) {
            if (origen != null) {
                mover(casilla);
            }
        } else if (unidad.esSeleccionable()) {
            seleccionar(casilla, (VistaMech) unidad);
        }
    }

    private void seleccionar(VistaCasilla casilla, VistaMech mech) {
        deseleccionar();
        origen = casilla;
        mechSeleccionado = mech;
        mechSeleccionado.seleccionar();
        botonDeshacer.setVisible(casillasAnteriores.containsKey(mechSeleccionado));
    }

    private void mover(VistaCasilla destino) {
        if (mechSeleccionado == null || origen == null) {
            return;
        }

        Mech mech = obtenerMechSeleccionado();
        if (mech == null) {
            mensaje.mostrar("No hay un Mech asociado a la unidad seleccionada");
            return;
        }

        try {
            faseJugador.moverMech(mech, origen.getCasilla(), destino.getCasilla());
        } catch (IllegalStateException e) {
            mensaje.mostrar(e.getMessage());
            return;
        }

        VistaCasilla casillaSalida = origen;
        origen.quitarUnidad();
        mechSeleccionado.deseleccionar();
        destino.ponerUnidad(mechSeleccionado);
        casillasAnteriores.put(mechSeleccionado, casillaSalida);
        limpiarSeleccion();
    }

    private void deshacer() {
        if (mechSeleccionado == null || origen == null) {
            return;
        }

        VistaCasilla anterior = casillasAnteriores.get(mechSeleccionado);
        if (anterior == null) {
            return;
        }

        if (anterior.getVistaUnidad() != null) {
            mensaje.mostrar("No se puede deshacer: la casilla anterior está ocupada");
            return;
        }

        Mech mech = obtenerMechSeleccionado();
        if (mech == null) {
            mensaje.mostrar("No hay un Mech asociado a la unidad seleccionada");
            return;
        }

        try {
            faseJugador.deshacerMovimiento(mech);
        } catch (IllegalStateException e) {
            mensaje.mostrar(e.getMessage());
            return;
        }

        casillasAnteriores.remove(mechSeleccionado);
        origen.quitarUnidad();
        mechSeleccionado.deseleccionar();
        anterior.ponerUnidad(mechSeleccionado);
        limpiarSeleccion();
    }


    private Mech obtenerMechSeleccionado() {
        if (mechSeleccionado == null) {
            return null;
        }
        return mechSeleccionado.getMech();
    }

    private void deseleccionar() {
        if (mechSeleccionado != null) {
            mechSeleccionado.deseleccionar();
        }
        limpiarSeleccion();
    }

    private void limpiarSeleccion() {
        origen = null;
        mechSeleccionado = null;
        botonDeshacer.setVisible(false);
    }
}