package edu.fiuba.algo3.controllers;

import edu.fiuba.algo3.modelo.turno.FaseJugador;
import edu.fiuba.algo3.modelo.ubicacion.Casilla;
import edu.fiuba.algo3.modelo.ubicacion.Direccion;
import edu.fiuba.algo3.modelo.ubicacion.Tablero;
import edu.fiuba.algo3.modelo.unidad.Mech;
import edu.fiuba.algo3.vistas.*;
import javafx.scene.control.Button;
import javafx.scene.control.ToggleButton;
import javafx.scene.input.MouseEvent;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public class ControladorDeMovimiento {

    private static final int DIMENSION = 8;

    private final FaseJugador faseJugador;
    private final Map<VistaCasilla, Casilla> casillaPorVista = new HashMap<>();
    private final Button botonDeshacer;
    private final VistaMensaje mensaje;
    private final Tablero tablero;
    private final VistaPartida vistaPartida;
    private final ToggleButton botonAtacar;
    private final ControladorTablero controladorTablero;
    private ReproductorSonido sonidoMovimiento;
    private ReproductorSonido sonidoDeshacerMovimiento;

    private VistaCasilla origen;
    private VistaMech mechSeleccionado;

    public ControladorDeMovimiento(VistaTablero vistaTablero, Tablero tablero,
                                   VistaPartida vistaPartida,
                                   Button botonDeshacer, VistaMensaje mensaje, ToggleButton botonAtacar,ControladorTablero controladorTablero) {
        this.vistaPartida = vistaPartida;
        this.faseJugador = vistaPartida.getFaseJugador();
        this.mensaje = mensaje;
        this.botonDeshacer = botonDeshacer;
        this.botonAtacar = botonAtacar;
        this.controladorTablero = controladorTablero;
        this.tablero = tablero;

        this.botonDeshacer.setVisible(false);
        this.botonDeshacer.setOnAction(e -> deshacer());

        this.botonAtacar.setDisable(true);
        this.botonAtacar.setOnAction(e -> mostrarOpciones());
        this.sonidoMovimiento = new ReproductorSonido("/sonidos/mech/pasoMech.wav");
        this.sonidoDeshacerMovimiento = new ReproductorSonido("/sonidos/mech/deshacerMovimiento.wav");


        List<Casilla> casillas = tablero.obtenerCasillas();

        for (int indice = 0; indice < casillas.size(); indice++) {
            Casilla casilla = casillas.get(indice);
            VistaCasilla vista = vistaTablero.obtenerVistaEn(indice % DIMENSION, indice / DIMENSION);
            casillaPorVista.put(vista, casilla);
            vista.addEventHandler(MouseEvent.MOUSE_CLICKED, evento -> alClickear(vista));
        }
    }

    private void alClickear(VistaCasilla vista) {
        if (!vistaPartida.partidaEnCurso()) {
            return;
        }

        VistaUnidad unidad = vista.getVistaUnidad();

        if(mechSeleccionado != null && botonAtacar.isSelected()) {
            atacar(vista);
            return;
        }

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

        mech.seleccionar();

        botonAtacar.setDisable(false);

        botonDeshacer.setVisible(faseJugador.puedeDeshacerMovimiento(mech.getMech()));

        mostrarOpciones();
    }

    private void mover(VistaCasilla destino) {
        Casilla casillaOrigen = casillaPorVista.get(origen);
        Casilla casillaDestino = casillaPorVista.get(destino);
        Mech mech = mechSeleccionado.getMech();

        try{
            List<Direccion> camino = tablero.caminoHasta(casillaOrigen, casillaDestino).orElseThrow(
                    () -> new IllegalArgumentException("La casilla destino no es alcanzable"));
            faseJugador.moverMech(mech, casillaOrigen, camino);
            sonidoMovimiento.reproducir();
        } catch (RuntimeException error) {
            mensaje.mostrar(error.getMessage());
            return;
        }
        actualizarDespuesDeAccion();
    }

    private void deshacer() {
        if (!vistaPartida.partidaEnCurso() || mechSeleccionado == null) {
            return;
        }

        try {
            faseJugador.deshacerMovimiento(mechSeleccionado.getMech());
            sonidoDeshacerMovimiento.reproducir();

        } catch (RuntimeException error) {
            mensaje.mostrar(error.getMessage());
            return;
        }

        actualizarDespuesDeAccion();
    }

    public void limpiarSeleccion() {
        deseleccionar();
    }

    private void deseleccionar() {
        if (mechSeleccionado != null) {
            mechSeleccionado.deseleccionar();
        }

        limpiarResaltados();

        origen = null;
        mechSeleccionado = null;

        botonDeshacer.setVisible(false);
        botonAtacar.setSelected(false);
        botonAtacar.setDisable(true);
    }

    public void mostrarOpciones() {
        limpiarResaltados();

        if (!vistaPartida.partidaEnCurso() || mechSeleccionado == null) {
            return;
        }

        origen.resaltarSeleccion();

        Mech mech = mechSeleccionado.getMech();
        Casilla casillaOrigen = casillaPorVista.get(origen);

        if(botonAtacar.isSelected()){
            List<Casilla> objetivos = tablero.objetivosValidosDe(mech);

            for(VistaCasilla vista : casillaPorVista.keySet()){
                if(objetivos.contains(casillaPorVista.get(vista))){
                    vista.resaltarObjetivo();
                }
            }

        }
        else if(faseJugador.puedeMover(mech)){
            List<Casilla> alcanzables = tablero.casillasAlcanzablesDesde(casillaOrigen, mech, mech.guardarPasos());

            for(VistaCasilla vista : casillaPorVista.keySet()){
                if(alcanzables.contains(casillaPorVista.get(vista))){
                    vista.resaltarMovimiento();
                }
            }
        }
    }

    public void limpiarResaltados() {
        for(VistaCasilla vista : casillaPorVista.keySet()) {
            vista.quitarResaltado();
        }
    }

    public void atacar(VistaCasilla destino) {
        if (!vistaPartida.partidaEnCurso() || mechSeleccionado == null || origen == null) {
            return;
        }

        Mech mech = mechSeleccionado.getMech();

        Casilla casillaOrigen = casillaPorVista.get(origen);
        Casilla casillaDestino = casillaPorVista.get(destino);

        if (!tablero.objetivosValidosDe(mech).contains(casillaDestino)) {
            mensaje.mostrar("El objetivo no es valido");
            return;
        }

        try {
            faseJugador.atacarConMech(mech, casillaOrigen, casillaDestino);

        } catch  (RuntimeException error) {
            mensaje.mostrar(error.getMessage());
            return;
        }
        actualizarDespuesDeAccion();
    }

    public void actualizarDespuesDeAccion() {
        deseleccionar();

        vistaPartida.actualizarUnidades();
        vistaPartida.actualizarHUD();

        controladorTablero.actualizar();

        controladorTablero.mostrarAtaquesAnunciados(faseJugador.obtenerAtaquesAnunciados());
        controladorTablero.mostrarEmergencia(
                vistaPartida.partidaEnCurso() ? faseJugador.obtenerCasillaMarcada() : Optional.empty()
        );
    }
}