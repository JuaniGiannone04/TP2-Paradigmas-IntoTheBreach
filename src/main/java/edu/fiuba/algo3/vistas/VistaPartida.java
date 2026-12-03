package edu.fiuba.algo3.vistas;

import edu.fiuba.algo3.modelo.Juego;
import edu.fiuba.algo3.modelo.turno.FaseJugador;
import edu.fiuba.algo3.modelo.ubicacion.Casilla;
import edu.fiuba.algo3.modelo.ubicacion.Tablero;
import edu.fiuba.algo3.modelo.unidad.Mech;
import edu.fiuba.algo3.modelo.unidad.Unidad;
import edu.fiuba.algo3.modelo.unidad.Vek;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class VistaPartida {

    private static final int DIMENSION  = 8;
    private final Juego juego;
    private final FaseJugador faseJugador;
    private final Tablero tablero;
    private final VistaTablero vistaTablero;
    private final VistaRedElectrica vistaRedElectrica;
    private final VistaContadorEdificios vistaContadorEdificios;
    private final VistaEstadoTurno vistaEstadoTurno;
    private final VistaFinPartida vistaFinPartida;
    private final FabricaVistaVek fabricaVistaVek = new FabricaVistaVek();


    public VistaPartida(Juego juego, VistaTablero vistaTablero,
                        VistaRedElectrica vistaRedElectrica,
                        VistaContadorEdificios vistaContadorEdificios,
                        VistaEstadoTurno vistaEstadoTurno,
                        VistaFinPartida vistaFinPartida) {
        this.juego = juego;
        this.tablero = juego.getTablero();
        this.vistaTablero = vistaTablero;
        this.vistaRedElectrica = vistaRedElectrica;
        this.vistaContadorEdificios = vistaContadorEdificios;
        this.vistaEstadoTurno = vistaEstadoTurno;
        this.vistaFinPartida = vistaFinPartida;

        List<Casilla> casillasModelo = juego.getTablero().obtenerCasillas();


        colocarMech(casillasModelo, vistaTablero, TipoDeMech.PUNIO ,1, 5);
        colocarMech(casillasModelo, vistaTablero, TipoDeMech.ARTILLERIA, 4, 4);
        colocarMech(casillasModelo, vistaTablero, TipoDeMech.CANION, 7, 4);

        this.faseJugador = (FaseJugador) juego.avanzarFase();
        actualizarUnidades();
        actualizarHUD();
    }

    public boolean partidaEnCurso() {
        return juego.partidaEnCurso();
    }

    public void actualizarHUD() {
        vistaRedElectrica.actualizar();
        vistaContadorEdificios.actualizar();
        vistaEstadoTurno.actualizar(faseJugador.deshacerDisponible());
        vistaFinPartida.actualizar(juego);
    }

    public FaseJugador getFaseJugador() {
        return faseJugador;
    }

    private void colocarMech(List<Casilla> casillasModelo, VistaTablero vistaTablero,
                             TipoDeMech tipo, int columna, int fila) {
        Casilla casillaModelo = casillasModelo.get(fila * DIMENSION + columna);

        Mech mech = (Mech) casillaModelo.getUnidad();

        new VistaMech(tipo, mech).ubicarEn(vistaTablero, columna, fila);
    }

    public void actualizarUnidades() {
        List<Casilla> casillas = tablero.obtenerCasillas();
        Map<Unidad, VistaUnidad> vistas = new HashMap<>();

        for (int i = 0; i < casillas.size(); i++) {
            VistaCasilla vistaCasilla = vistaTablero.obtenerVistaEn(i % DIMENSION, i / DIMENSION);

            VistaUnidad vistaUnidad = vistaCasilla.getVistaUnidad();

            if (vistaUnidad != null) {
                vistas.put(vistaUnidad.obtenerUnidad(), vistaUnidad);
                vistaCasilla.quitarUnidad();
            }
        }

        for (Vek vek : tablero.obtenerVeks()) {
            if (!vistas.containsKey(vek)) {
                vistas.put(vek, fabricaVistaVek.crear(vek));
            }
        }

        for (int i = 0; i < casillas.size(); i++) {
            Casilla casilla = casillas.get(i);

            if (!casilla.estaOcupada()) {
                continue;
            }

            VistaUnidad vistaUnidad = vistas.get(casilla.getUnidad());
            if (vistaUnidad != null) {
                vistaUnidad.actualizarEstado();
                vistaUnidad.ubicarEn(vistaTablero, i % DIMENSION, i / DIMENSION);
            }
        }
    }

}