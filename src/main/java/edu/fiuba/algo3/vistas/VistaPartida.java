package edu.fiuba.algo3.vistas;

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

    private final FaseJugador faseJugador;

    public VistaPartida(Tablero tablero, VistaTablero vistaTablero) {
        List<Casilla> casillasModelo = tablero.obtenerCasillas();

        Mech mechPunio = new Mech(new Punio(), 5);
        Mech mechArtilleria = new Mech(new Artilleria(), 5);
        Mech mechCanion = new Mech(new Canion(), 5);

        colocarMech(casillasModelo, vistaTablero, TipoDeMech.PUNIO, mechPunio, 1, 5);
        colocarMech(casillasModelo, vistaTablero, TipoDeMech.ARTILLERIA, mechArtilleria, 4, 4);
        colocarMech(casillasModelo, vistaTablero, TipoDeMech.CANION, mechCanion, 7, 4);

        colocarVek(casillasModelo, vistaTablero, TipoDeVek.SALTADOR, new Saltador(), 2, 3);
        colocarVek(casillasModelo, vistaTablero, TipoDeVek.LUCIERNAGA, new Luciernaga(), 3, 4);
        colocarVek(casillasModelo, vistaTablero, TipoDeVek.AVISPON, new Avispon(), 5, 5);

        Turno turno = new Turno(tablero);
        this.faseJugador = (FaseJugador) turno.avanzarFase();
    }

    public FaseJugador getFaseJugador() {
        return faseJugador;
    }

    private void colocarMech(List<Casilla> casillasModelo, VistaTablero vistaTablero,
                             TipoDeMech tipo, Mech mech, int columna, int fila) {
        new VistaMech(tipo, mech).ubicarEn(vistaTablero, columna, fila);
        Casilla casillaModelo = casillasModelo.get(fila * 8 + columna);
        casillaModelo.colocarUnidad(mech);
    }

    private void colocarVek(List<Casilla> casillasModelo, VistaTablero vistaTablero,
                            TipoDeVek tipo, Vek vek, int columna, int fila) {
        vistaTablero.colocar(new VistaVek(tipo, vek), columna, fila);
        Casilla casillaModelo = casillasModelo.get(fila * 8 + columna);
        casillaModelo.colocarUnidad(vek);
    }
}