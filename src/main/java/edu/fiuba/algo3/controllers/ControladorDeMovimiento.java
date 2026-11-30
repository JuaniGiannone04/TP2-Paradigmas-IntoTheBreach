package edu.fiuba.algo3.controllers;

import edu.fiuba.algo3.modelo.turno.FaseJugador;
import edu.fiuba.algo3.modelo.ubicacion.Casilla;
import edu.fiuba.algo3.modelo.ubicacion.Direccion;
import edu.fiuba.algo3.modelo.ubicacion.Tablero;
import edu.fiuba.algo3.modelo.unidad.Mech;
import edu.fiuba.algo3.vistas.*;
import javafx.scene.control.Button;
import javafx.scene.input.MouseEvent;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ControladorDeMovimiento {

    private static final int DIMENSION = 8;

    private final FaseJugador faseJugador;
    private final Map<VistaCasilla, Casilla> casillaPorVista = new HashMap<>();
    private final Button botonDeshacer;
    private final VistaMensaje mensaje;
    private final Tablero tablero;
    private final VistaPartida vistaPartida;

    private VistaCasilla origen;
    private VistaMech mechSeleccionado;

    public ControladorDeMovimiento(VistaTablero vistaTablero, Tablero tablero,
                                   VistaPartida vistaPartida,
                                   Button botonDeshacer, VistaMensaje mensaje) {
        this.vistaPartida = vistaPartida;
        this.faseJugador = vistaPartida.getFaseJugador();
        this.mensaje = mensaje;
        this.botonDeshacer = botonDeshacer;
        this.botonDeshacer.setVisible(false);
        this.botonDeshacer.setOnAction(e -> deshacer());
        this.tablero = tablero;


        List<Casilla> casillas = tablero.obtenerCasillas();
        for (int indice = 0; indice < casillas.size(); indice++) {
            Casilla casilla = casillas.get(indice);
            VistaCasilla vista = vistaTablero.obtenerVistaEn(indice % DIMENSION, indice / DIMENSION);
            casillaPorVista.put(vista, casilla);
            vista.addEventHandler(MouseEvent.MOUSE_CLICKED, evento -> alClickear(vista));
        }
    }

    private void alClickear(VistaCasilla vista) {
        VistaUnidad unidad = vista.getVistaUnidad();

        if (unidad == null) {
            if (origen != null) {
                mover(vista);
            }
        } else if (unidad.esSeleccionable()) {
            seleccionar(vista, (VistaMech) unidad);
        }
    }

    private void seleccionar(VistaCasilla vista, VistaMech mech) {
        deseleccionar();

        origen = vista;
        mechSeleccionado = mech;

        origen.resaltarSeleccion();
        mech.seleccionar();

        botonDeshacer.setVisible(faseJugador.puedeDeshacerMovimiento(mech.getMech()));
    }

    private void mover(VistaCasilla destino) {
        Casilla casillaOrigen = casillaPorVista.get(origen);
        Casilla casillaDestino = casillaPorVista.get(destino);
        Mech mech = mechSeleccionado.getMech();

        try{
            List<Direccion> camino = tablero.caminoHasta(casillaOrigen, casillaDestino).orElseThrow(
                    () -> new IllegalArgumentException("La casilla destino no es alcanzable"));
            faseJugador.moverMech(mech, casillaOrigen, camino);
        } catch (RuntimeException error) {
            mensaje.mostrar(error.getMessage());
            return;
        }
        vistaPartida.actualizarUnidades();
        deseleccionar();
    }

    private void deshacer() {
        if (mechSeleccionado == null) {
            return;
        }

        try {
            faseJugador.deshacerMovimiento(mechSeleccionado.getMech());
        } catch (RuntimeException error) {
            mensaje.mostrar(error.getMessage());
            return;
        }

        deseleccionar();
        vistaPartida.actualizarUnidades();
    }

    private void deseleccionar() {
        if (mechSeleccionado != null) {
            mechSeleccionado.deseleccionar();
        }
        if (origen != null) {
            origen.quitarResaltado();
        }
        origen = null;
        mechSeleccionado = null;
        botonDeshacer.setVisible(false);
    }
}