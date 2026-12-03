package edu.fiuba.algo3.entrega_2;

import edu.fiuba.algo3.modelo.GeneradorDeJuego;
import edu.fiuba.algo3.modelo.GeneradorDeTablero;
import edu.fiuba.algo3.modelo.Juego;
import edu.fiuba.algo3.modelo.RedElectrica;
import edu.fiuba.algo3.modelo.arma.Arma;
import edu.fiuba.algo3.modelo.partida.EnCurso;
import edu.fiuba.algo3.modelo.terreno.Edificio;
import edu.fiuba.algo3.modelo.terreno.Suelo;
import edu.fiuba.algo3.modelo.turno.*;
import edu.fiuba.algo3.modelo.ubicacion.Casilla;
import edu.fiuba.algo3.modelo.ubicacion.Direccion;
import edu.fiuba.algo3.modelo.ubicacion.Tablero;
import edu.fiuba.algo3.modelo.unidad.Mech;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import static org.junit.Assert.*;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.mock;

public class JuegoTest {

    @Test
    public void test01PartidaGanadaAlCompletarCincoTurnosConRedViva() {
        Casilla casillaConMech = new Casilla(new Suelo());
        Arma arma = mock(Arma.class);
        Mech mech = new Mech(arma,3);

        casillaConMech.colocarUnidad(mech);
        Tablero tablero = new Tablero(List.of(casillaConMech));
        Turno turno = new Turno(tablero);
        Juego juego = new Juego(tablero, new RedElectrica(5), turno, new EnCurso());

        for (int i = 0; i < 5; i++) {
            juego.avanzarTurno();
        }

        assertThrows(IllegalStateException.class, () -> juego.avanzarTurno());
    }

    @Test
    public void test02PartidaNoAvanzaSiTieneRedDeEnergiaCero() {
        RedElectrica redElectrica = new RedElectrica(5);
        List<Casilla> casillas = new ArrayList<>();
        Tablero tablero = new Tablero(casillas);
        Turno turno = new Turno(tablero);
        Juego juego = new Juego(tablero, redElectrica, turno, new EnCurso());


        for (int i = 0; i < 5; i++) {
            Casilla casillaEdificio = new Casilla(new Edificio(redElectrica));
            casillaEdificio.recibirDanio(1);
            casillas.add(casillaEdificio);
        }

        juego.avanzarTurno();
        assertEquals(0, juego.getEnergiaRedElectrica());
        assertThrows(IllegalStateException.class, () -> juego.avanzarTurno());
    }

    @Test
    public void test03PartidaContinuaConMechsYRedVivaYTerminaAlQuedarSinMechs() {
        RedElectrica redElectrica = new RedElectrica(5);
        Casilla casillaMech1 = new Casilla(new Suelo());
        Casilla casillaMech2 = new Casilla(new Suelo());
        Casilla casillaEdificio = new Casilla(new Edificio(redElectrica));

        Arma arma1 = mock(Arma.class);
        Arma arma2 = mock(Arma.class);
        Mech mech1 = new Mech(arma1, 3);
        Mech mech2 = new Mech(arma2, 3);

        casillaMech1.colocarUnidad(mech1);
        casillaMech2.colocarUnidad(mech2);

        Tablero tablero = new Tablero(List.of(casillaMech1, casillaMech2, casillaEdificio));
        Turno turno = new Turno(tablero);
        Juego juego = new Juego(tablero, redElectrica, turno, new EnCurso());

        juego.avanzarTurno();
        assertEquals(2, tablero.cantidadDeMechs());
        assertTrue(juego.getEnergiaRedElectrica() > 0);

        casillaEdificio.recibirDanio(1);
        juego.avanzarTurno();
        assertEquals(4, juego.getEnergiaRedElectrica());
        assertEquals(2, tablero.cantidadDeMechs());

        casillaMech1.recibirDanio(mech1.getVidaActual());
        juego.avanzarTurno();
        assertEquals(1, tablero.cantidadDeMechs());

        casillaMech2.recibirDanio(mech2.getVidaActual());
        juego.avanzarTurno();
        assertEquals(0, tablero.cantidadDeMechs());
        assertThrows(IllegalStateException.class, () -> juego.avanzarTurno());
    }

    @Test
    public void test04JuegoPermiteAvanzarIndividualmenteLasFases() {
        Casilla casilla = new Casilla(new Suelo());
        casilla.colocarUnidad(new Mech(mock(Arma.class), 3));

        Tablero tablero = new Tablero(List.of(casilla));
        Turno turno = new Turno(tablero);

        Juego juego = new Juego(tablero, new RedElectrica(5), turno, new EnCurso());

        assertTrue(juego.faseActual() instanceof FaseVek);
        assertTrue(juego.avanzarFase() instanceof FaseJugador);
        assertTrue(juego.avanzarFase() instanceof FaseResolucion);
        assertTrue(juego.avanzarFase() instanceof FaseEmergencia);
        assertTrue(juego.avanzarFase() instanceof FaseVek);

        assertEquals(2, juego.numeroTurno());
    }

    @Test
    public void test05CicloCompletoDeTurnoEnTablero8x8ResuelveAtaquesEmergeVekYPreparaNuevoTurno() {
        GeneradorDeJuego generador = new GeneradorDeJuego(new GeneradorDeTablero(), new GeneradorDeFases());
        Juego juego = generador.crearJuego();
        List<Casilla> casillas = juego.getTablero().obtenerCasillas();

        FaseJugador faseJugador = (FaseJugador) juego.avanzarFase();

        assertEquals(1, juego.numeroTurno());
        assertEquals(3, juego.getTablero().obtenerVeks().size());
        assertEquals(Optional.of(casillas.get(4)), faseJugador.obtenerCasillaMarcada());
        assertFalse(faseJugador.obtenerAtaquesAnunciados().isEmpty());

        Casilla origenMech = casillas.get(5 * 8 + 1);
        Mech mechCombate = (Mech) origenMech.getUnidad();
        faseJugador.moverMech(mechCombate, origenMech, List.of(Direccion.ESTE));

        assertFalse(faseJugador.puedeMover(mechCombate));
        assertTrue(faseJugador.deshacerDisponible());

        juego.avanzarTurno();
        if (juego.partidaEnCurso()) {
            juego.avanzarFase();
        }

        assertTrue(juego.partidaEnCurso());
        assertEquals(2, juego.numeroTurno());
        assertTrue(juego.getEnergiaRedElectrica() < 5);
        assertEquals(4, juego.getTablero().obtenerVeks().size());
        assertEquals(Optional.of(casillas.get(6)), faseJugador.obtenerCasillaMarcada());
        assertFalse(faseJugador.obtenerAtaquesAnunciados().isEmpty());
        assertTrue(faseJugador.puedeMover(mechCombate));
        assertEquals(3, mechCombate.guardarPasos());
        assertTrue(faseJugador.deshacerDisponible());
    }

    @Test
    public void test06AlCompletarTurno5ConRedVivaLaPartidaTerminaEnVictoriaSinAvanzarAlTurno6() {
        Casilla casillaConMech = new Casilla(new Suelo());
        casillaConMech.colocarUnidad(new Mech(mock(Arma.class), 3));

        Tablero tablero = new Tablero(List.of(casillaConMech));
        Turno turno = new Turno(tablero);
        Juego juego = new Juego(tablero, new RedElectrica(5), turno, new EnCurso());

        for (int i = 0; i < 5; i++) {
            juego.avanzarFase();
            juego.avanzarTurno();
            if (juego.partidaEnCurso()) {
                juego.avanzarFase();
            }
        }

        assertFalse(juego.partidaEnCurso());
        assertTrue(juego.fueGanada());
        assertEquals(5, juego.numeroTurno());
    }

    @Test
    public void test07JuegoExponeTotalDeTurnosYMetricasFinales() {
        Casilla casillaConMech = new Casilla(new Suelo());
        Casilla casillaVek = new Casilla(new Suelo());
        casillaConMech.conectarVecina(Direccion.ESTE, casillaVek);
        casillaVek.conectarVecina(Direccion.OESTE, casillaConMech);

        Mech mech = new Mech(new edu.fiuba.algo3.modelo.arma.Punio(), 3);
        casillaConMech.colocarUnidad(mech);

        Tablero tablero = new Tablero(List.of(casillaConMech, casillaVek));
        edu.fiuba.algo3.modelo.unidad.Saltador saltador = new edu.fiuba.algo3.modelo.unidad.Saltador();
        tablero.registrarVek(saltador);
        casillaVek.colocarUnidad(saltador);

        Turno turno = new Turno(tablero);
        Juego juego = new Juego(tablero, new RedElectrica(5), turno, new EnCurso());

        assertEquals(5, juego.totalTurnos());

        FaseJugador faseJugador = (FaseJugador) juego.avanzarFase();
        assertTrue(faseJugador.deshacerDisponible());

        faseJugador.atacarConMech(mech, casillaConMech, casillaVek);
        assertEquals(1, juego.cantidadVeksEliminados());
        assertEquals(5, juego.getEnergiaRedElectrica());
    }

}