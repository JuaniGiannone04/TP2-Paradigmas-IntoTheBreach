package edu.fiuba.algo3.vistas;

import edu.fiuba.algo3.modelo.Juego;
import edu.fiuba.algo3.modelo.arma.Artilleria;
import edu.fiuba.algo3.modelo.arma.Canion;
import edu.fiuba.algo3.modelo.arma.Punio;
import edu.fiuba.algo3.modelo.turno.FaseJugador;
import edu.fiuba.algo3.modelo.turno.Turno;
import edu.fiuba.algo3.modelo.ubicacion.Casilla;
import edu.fiuba.algo3.modelo.ubicacion.Tablero;
import edu.fiuba.algo3.modelo.unidad.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class VistaPartida {

    private static final int DIMENSION  = 8;
    private final FaseJugador faseJugador;
    private final Tablero tablero;
    private final VistaTablero vistaTablero;


    public VistaPartida(Juego juego, VistaTablero vistaTablero) {
        this.tablero = juego.getTablero();
        this.vistaTablero = vistaTablero;

        List<Casilla> casillasModelo = juego.getTablero().obtenerCasillas();


        colocarMech(casillasModelo, vistaTablero, TipoDeMech.PUNIO ,1, 5);
        colocarMech(casillasModelo, vistaTablero, TipoDeMech.ARTILLERIA, 4, 4);
        colocarMech(casillasModelo, vistaTablero, TipoDeMech.CANION, 7, 4);

        colocarVek(casillasModelo, vistaTablero, TipoDeVek.SALTADOR, 2, 3);
        colocarVek(casillasModelo, vistaTablero, TipoDeVek.LUCIERNAGA, 5, 5);
        colocarVek(casillasModelo, vistaTablero, TipoDeVek.AVISPON, 3, 4);

        this.faseJugador = (FaseJugador) juego.avanzarFase();
        actualizarUnidades();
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

    private void colocarVek(List<Casilla> casillasModelo, VistaTablero vistaTablero,
                            TipoDeVek tipo, int columna, int fila) {
        Casilla casillaModelo = casillasModelo.get(fila * DIMENSION + columna);

        Vek vek = (Vek) casillaModelo.getUnidad();

        vistaTablero.colocar(new VistaVek(tipo, vek), columna, fila);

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

        for (int i = 0; i < casillas.size(); i++) {
            Casilla casilla = casillas.get(i);

            if (!casilla.estaOcupada()) {
                continue;
            }

            Unidad unidad = casilla.getUnidad();
            VistaUnidad vistaUnidad = vistas.get(unidad);

            if (vistaUnidad == null) {
                vistaUnidad = crearVistaVek((Vek) unidad);
            }

            int columna = i % DIMENSION;
            int fila = i / DIMENSION;

            if (vistaUnidad instanceof VistaMech) {
                ((VistaMech) vistaUnidad).ubicarEn(vistaTablero, columna, fila);
            } else {
                vistaTablero.colocar(vistaUnidad, columna, fila);
            }
        }
    }
        private VistaVek crearVistaVek(Vek vek){
            if(vek instanceof Saltador){
                return new VistaVek(TipoDeVek.SALTADOR, vek);
            }

            if(vek instanceof Luciernaga){
                return new VistaVek(TipoDeVek.LUCIERNAGA, vek);
            }

            if(vek instanceof Avispon){
                return new VistaVek(TipoDeVek.AVISPON, vek);
            }
            throw new IllegalArgumentException("Tipo de vek desconocido");
        }


}