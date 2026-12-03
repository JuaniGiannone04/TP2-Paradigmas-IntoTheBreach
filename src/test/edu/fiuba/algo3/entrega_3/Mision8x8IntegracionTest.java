package edu.fiuba.algo3.entrega_3;

import edu.fiuba.algo3.modelo.GeneradorDeJuego;
import edu.fiuba.algo3.modelo.GeneradorDeTablero;
import edu.fiuba.algo3.modelo.Juego;
import edu.fiuba.algo3.modelo.RedElectrica;
import edu.fiuba.algo3.modelo.arma.Artilleria;
import edu.fiuba.algo3.modelo.arma.Canion;
import edu.fiuba.algo3.modelo.arma.Punio;
import edu.fiuba.algo3.modelo.partida.EnCurso;
import edu.fiuba.algo3.modelo.terreno.Acido;
import edu.fiuba.algo3.modelo.terreno.Agua;
import edu.fiuba.algo3.modelo.terreno.Edificio;
import edu.fiuba.algo3.modelo.terreno.Montana;
import edu.fiuba.algo3.modelo.terreno.Suelo;
import edu.fiuba.algo3.modelo.turno.AparicionVek;
import edu.fiuba.algo3.modelo.turno.AtaqueAnunciado;
import edu.fiuba.algo3.modelo.turno.Emergencia;
import edu.fiuba.algo3.modelo.turno.FaseJugador;
import edu.fiuba.algo3.modelo.turno.GeneradorDeFases;
import edu.fiuba.algo3.modelo.turno.Turno;
import edu.fiuba.algo3.modelo.ubicacion.Casilla;
import edu.fiuba.algo3.modelo.ubicacion.Celda;
import edu.fiuba.algo3.modelo.ubicacion.Direccion;
import edu.fiuba.algo3.modelo.ubicacion.Tablero;
import edu.fiuba.algo3.modelo.unidad.Avispon;
import edu.fiuba.algo3.modelo.unidad.Luciernaga;
import edu.fiuba.algo3.modelo.unidad.Mech;
import edu.fiuba.algo3.modelo.unidad.Saltador;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Optional;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

public class Mision8x8IntegracionTest {

    private static final int DIMENSION = 8;

    private List<Casilla> crearGrilla8x8Vacia() {
        return new ArrayList<>(new GeneradorDeTablero().crearTablero().obtenerCasillas());
    }

    private Casilla en(List<Casilla> casillas, int fila, int columna) {
        return casillas.get(fila * DIMENSION + columna);
    }

    @Test
    public void test01MisionCompleta8x8ConEmpujeDeAtaqueAnunciadoBloqueoDeEmergenciaYVictoriaEn5Turnos() {
        List<Casilla> casillas = crearGrilla8x8Vacia();
        RedElectrica redElectrica = new RedElectrica(5);

        en(casillas, 1, 2).cambiarTerreno(new Edificio(redElectrica));
        en(casillas, 1, 5).cambiarTerreno(new Edificio(redElectrica));
        en(casillas, 0, 0).cambiarTerreno(new Montana());
        en(casillas, 6, 6).cambiarTerreno(new Agua());
        en(casillas, 4, 6).cambiarTerreno(new Acido());

        Mech mechPunio = new Mech(new Punio(), 3);
        Mech mechCanion = new Mech(new Canion(), 3);
        Mech mechArtilleria = new Mech(new Artilleria(), 2);

        en(casillas, 0, 3).colocarUnidad(mechPunio);
        en(casillas, 2, 0).colocarUnidad(mechCanion);
        en(casillas, 4, 3).colocarUnidad(mechArtilleria);

        Luciernaga luciernaga = new Luciernaga();
        Saltador saltador = new Saltador();
        en(casillas, 1, 3).colocarUnidad(luciernaga);
        en(casillas, 2, 2).colocarUnidad(saltador);

        Tablero tablero = new Tablero(casillas);
        assertEquals(64, tablero.obtenerCasillas().size());

        Emergencia emergencia = new Emergencia(List.of(
                new AparicionVek(en(casillas, 4, 4), new Avispon()),
                new AparicionVek(en(casillas, 5, 5), new Saltador()),
                new AparicionVek(en(casillas, 0, 6), new Saltador()),
                new AparicionVek(en(casillas, 6, 1), new Avispon()),
                new AparicionVek(en(casillas, 7, 0), new Luciernaga())
        ));

        Turno turno = new Turno(tablero, new GeneradorDeFases().generarFases(emergencia));
        Juego juego = new Juego(tablero, redElectrica, turno, new EnCurso());

        // Turno 1: Fase Vek -> Fase Jugador
        FaseJugador faseJugador = (FaseJugador) juego.avanzarFase();
        assertEquals(1, juego.numeroTurno());
        assertEquals(Optional.of(en(casillas, 4, 4)), faseJugador.obtenerCasillaMarcada());
        assertEquals(2, faseJugador.obtenerAtaquesAnunciados().size());
        for (AtaqueAnunciado ataque : faseJugador.obtenerAtaquesAnunciados()) {
            assertSame(en(casillas, 1, 2), ataque.getCeldaObjetivo());
        }

        // Mech Cañón empuja al Saltador de (2,2) a (2,3), desplazando su ataque hacia la Luciérnaga en (1,3)
        faseJugador.atacarConMech(mechCanion, en(casillas, 2, 0), en(casillas, 2, 2));
        assertEquals(1, saltador.getVidaActual());
        assertSame(saltador, en(casillas, 2, 3).getUnidad());
        assertSame(en(casillas, 1, 3), faseJugador.obtenerAtaquesAnunciados().get(1).getCeldaObjetivo());

        // Mech Artillería bloquea la emergencia programada en (4,4)
        faseJugador.moverMech(mechArtilleria, en(casillas, 4, 3), List.of(Direccion.ESTE));

        juego.avanzarTurno();
        assertTrue(juego.partidaEnCurso());

        // Resolución + Emergencia bloqueada: Luciérnaga dañada por el Saltador (3 -> 1 HP) y Artillería dañada (2 -> 1 HP)
        assertEquals(1, luciernaga.getVidaActual());
        assertEquals(1, mechArtilleria.getVidaActual());
        assertEquals(4, juego.getEnergiaRedElectrica());
        assertTrue(en(casillas, 1, 2).getTerreno() instanceof Suelo);
        assertEquals(2, juego.getTablero().obtenerVeks().size());

        // Turno 2: probar deshacer movimiento y eliminar los 2 Veks sobrevivientes
        juego.avanzarFase();
        assertEquals(2, juego.numeroTurno());

        faseJugador.moverMech(mechCanion, en(casillas, 2, 0), List.of(Direccion.SUR));
        assertSame(mechCanion, en(casillas, 3, 0).getUnidad());
        faseJugador.deshacerMovimiento(mechCanion);
        assertSame(mechCanion, en(casillas, 2, 0).getUnidad());
        assertFalse(faseJugador.deshacerDisponible());

        // Saltador se movió a (1,4) para atacar (1,5); Punio lo elimina
        faseJugador.moverMech(mechPunio, en(casillas, 0, 3), List.of(Direccion.ESTE));
        faseJugador.atacarConMech(mechPunio, en(casillas, 0, 4), en(casillas, 1, 4));
        assertEquals(0, saltador.getVidaActual());

        // Artillería en (4,4) se ubica en (3,3) y elimina a la Luciérnaga en (1,3)
        faseJugador.moverMech(mechArtilleria, en(casillas, 4, 4), List.of(Direccion.OESTE, Direccion.NORTE));
        faseJugador.atacarConMech(mechArtilleria, en(casillas, 3, 3), en(casillas, 1, 3));
        assertEquals(0, luciernaga.getVidaActual());
        assertEquals(2, juego.cantidadVeksEliminados());

        juego.avanzarTurno();

        // Turnos 3, 4 y 5: completar los 5 turnos defendiendo Red Eléctrica > 0 y al menos un Mech vivo
        for (int t = 3; t <= 5; t++) {
            assertTrue(juego.partidaEnCurso());
            assertEquals(t, juego.numeroTurno());
            juego.avanzarFase();
            juego.avanzarTurno();
        }

        assertFalse(juego.partidaEnCurso());
        assertTrue(juego.fueGanada());
        assertEquals(5, juego.numeroTurno());
        assertTrue(juego.getEnergiaRedElectrica() > 0);
        assertTrue(juego.cantidadVeksEliminados() >= 2);
        assertTrue(juego.getTablero().cantidadDeMechs() > 0);
        assertThrows(IllegalStateException.class, juego::avanzarFase);
    }

    @Test
    public void test02DerrotaEnTablero8x8CuandoRedElectricaLlegaACero() {
        List<Casilla> casillas = crearGrilla8x8Vacia();
        RedElectrica redElectrica = new RedElectrica(5);

        en(casillas, 1, 2).cambiarTerreno(new Edificio(redElectrica));
        en(casillas, 1, 3).cambiarTerreno(new Edificio(redElectrica));
        en(casillas, 1, 4).cambiarTerreno(new Edificio(redElectrica));
        en(casillas, 3, 2).cambiarTerreno(new Edificio(redElectrica));
        en(casillas, 3, 3).cambiarTerreno(new Edificio(redElectrica));

        en(casillas, 7, 0).colocarUnidad(new Mech(new Punio(), 3));
        en(casillas, 7, 3).colocarUnidad(new Mech(new Canion(), 3));
        en(casillas, 7, 6).colocarUnidad(new Mech(new Artilleria(), 2));

        en(casillas, 2, 2).colocarUnidad(new Saltador());
        en(casillas, 2, 3).colocarUnidad(new Saltador());
        en(casillas, 2, 4).colocarUnidad(new Saltador());

        Tablero tablero = new Tablero(casillas);
        Turno turno = new Turno(tablero, new GeneradorDeFases().generarFases(new Emergencia()));
        Juego juego = new Juego(tablero, redElectrica, turno, new EnCurso());

        // Turno 1: caen los 3 edificios de la fila 1 (Red: 5 -> 2)
        juego.avanzarFase();
        juego.avanzarTurno();
        assertEquals(2, juego.getEnergiaRedElectrica());
        assertTrue(juego.partidaEnCurso());

        // Turno 2: caen los 2 edificios de la fila 3 (Red: 2 -> 0)
        juego.avanzarFase();
        juego.avanzarTurno();

        assertEquals(0, juego.getEnergiaRedElectrica());
        assertEquals(0, tablero.cantidadDeEdificios());
        assertFalse(juego.partidaEnCurso());
        assertFalse(juego.fueGanada());
        assertThrows(IllegalStateException.class, juego::avanzarFase);
    }

    @Test
    public void test03DerrotaEnTablero8x8CuandoLosTresMechsSonDestruidos() {
        List<Casilla> casillas = crearGrilla8x8Vacia();
        RedElectrica redElectrica = new RedElectrica(5);

        en(casillas, 2, 2).colocarUnidad(new Mech(new Punio(), 3));
        en(casillas, 4, 2).colocarUnidad(new Mech(new Canion(), 3));
        en(casillas, 6, 2).colocarUnidad(new Mech(new Artilleria(), 2));

        en(casillas, 2, 3).colocarUnidad(new Saltador());
        en(casillas, 4, 3).colocarUnidad(new Saltador());
        en(casillas, 6, 3).colocarUnidad(new Saltador());

        Tablero tablero = new Tablero(casillas);
        Turno turno = new Turno(tablero, new GeneradorDeFases().generarFases(new Emergencia()));
        Juego juego = new Juego(tablero, redElectrica, turno, new EnCurso());

        // Turno 1: muere Artillería (2 HP), Punio y Cañón quedan en 1 HP
        juego.avanzarFase();
        juego.avanzarTurno();
        assertEquals(2, tablero.cantidadDeMechs());
        assertTrue(juego.partidaEnCurso());

        // Turno 2: mueren los 2 Mechs restantes -> 0 Mechs con Red Eléctrica intacta
        juego.avanzarFase();
        juego.avanzarTurno();

        assertEquals(0, tablero.cantidadDeMechs());
        assertEquals(5, juego.getEnergiaRedElectrica());
        assertFalse(juego.partidaEnCurso());
        assertFalse(juego.fueGanada());
        assertThrows(IllegalStateException.class, juego::avanzarTurno);
    }

    @Test
    public void test04Mapa8x8PorDefectoResuelveAtaquesAdyacentesDeVeksSobreEdificios() {
        GeneradorDeJuego generador = new GeneradorDeJuego(new GeneradorDeTablero(), new GeneradorDeFases());
        Juego juego = generador.crearJuego();
        List<Casilla> casillas = juego.getTablero().obtenerCasillas();

        FaseJugador faseJugador = (FaseJugador) juego.avanzarFase();

        Set<Celda> objetivosEsperados = Set.of(
                en(casillas, 2, 2),
                en(casillas, 2, 3),
                en(casillas, 5, 4)
        );
        Set<Celda> objetivosAnunciados = new HashSet<>();
        for (AtaqueAnunciado ataque : faseJugador.obtenerAtaquesAnunciados()) {
            objetivosAnunciados.add(ataque.getCeldaObjetivo());
        }

        assertEquals(3, faseJugador.obtenerAtaquesAnunciados().size());
        assertEquals(objetivosEsperados, objetivosAnunciados);

        juego.avanzarTurno();

        assertEquals(0, juego.getTablero().cantidadDeEdificios());
        assertEquals(2, juego.getEnergiaRedElectrica());
        assertTrue(en(casillas, 2, 2).getTerreno() instanceof Suelo);
        assertTrue(en(casillas, 2, 3).getTerreno() instanceof Suelo);
        assertTrue(en(casillas, 5, 4).getTerreno() instanceof Suelo);
        assertEquals(4, juego.getTablero().obtenerVeks().size());
    }
}
