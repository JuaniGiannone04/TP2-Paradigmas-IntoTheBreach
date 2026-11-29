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

import java.util.List;

public class VistaPartida {

    private static final int DIMENSION  = 8;
    private final FaseJugador faseJugador;


    public VistaPartida(Juego juego, VistaTablero vistaTablero) {

        List<Casilla> casillasModelo = juego.getTablero().obtenerCasillas();


        colocarMech(casillasModelo, vistaTablero, TipoDeMech.PUNIO ,1, 5);
        colocarMech(casillasModelo, vistaTablero, TipoDeMech.ARTILLERIA, 4, 4);
        colocarMech(casillasModelo, vistaTablero, TipoDeMech.CANION, 7, 4);

        colocarVek(casillasModelo, vistaTablero, TipoDeVek.SALTADOR, 2, 3);
        colocarVek(casillasModelo, vistaTablero, TipoDeVek.LUCIERNAGA, 3, 4);
        colocarVek(casillasModelo, vistaTablero, TipoDeVek.AVISPON, 5, 5);

        this.faseJugador = (FaseJugador) juego.avanzarFase();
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
}