package edu.fiuba.algo3.entrega_3;

import edu.fiuba.algo3.modelo.Juego;
import edu.fiuba.algo3.modelo.RedElectrica;
import edu.fiuba.algo3.modelo.arma.Punio;
import edu.fiuba.algo3.modelo.partida.EnCurso;
import edu.fiuba.algo3.modelo.terreno.Suelo;
import edu.fiuba.algo3.modelo.turno.*;
import edu.fiuba.algo3.modelo.ubicacion.Casilla;
import edu.fiuba.algo3.modelo.ubicacion.Direccion;
import edu.fiuba.algo3.modelo.ubicacion.Tablero;
import edu.fiuba.algo3.modelo.unidad.Mech;
import edu.fiuba.algo3.modelo.unidad.Saltador;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.Assert.*;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class PartidaIntegracionTest {

    @Test
    public void test01JugadorCompletaUnaMisionDeCincoTurnos(){
        Casilla origen = new Casilla(new Suelo());
        Casilla objetivo = new Casilla(new Suelo());
        Casilla ultima =  new Casilla(new Suelo());

        origen.conectarVecina(Direccion.ESTE, objetivo);
        objetivo.conectarVecina(Direccion.OESTE, origen);
        objetivo.conectarVecina(Direccion.ESTE, ultima);
        ultima.conectarVecina(Direccion.OESTE, objetivo);

        Mech mech = new Mech(new Punio(), 3);
        origen.colocarUnidad(mech);
        objetivo.colocarUnidad(new Saltador());

        Tablero tablero = new Tablero(List.of(origen, objetivo, ultima));

        Emergencia emergencia = new Emergencia(
                List.of(new AparicionVek(objetivo, new Saltador()),
                new AparicionVek(origen, new Saltador()),
                new AparicionVek(objetivo, new Saltador()),
                new AparicionVek(ultima, new Saltador()),
                new AparicionVek(objetivo, new Saltador())
                ));

        GeneradorDeFases generador = new GeneradorDeFases();
        Turno turno = new Turno(tablero, generador.generarFases(emergencia));
        Juego juego = new Juego(tablero, new RedElectrica(5), turno, new EnCurso());

        for(int numero = 1; numero <= 5; numero++){
            assertEquals(numero, juego.numeroTurno());
            assertTrue(juego.partidaEnCurso());

            FaseJugador faseJugador = (FaseJugador) juego.avanzarFase();

            if(numero == 3){
                faseJugador.moverMech(mech, origen, List.of(Direccion.ESTE));
                faseJugador.deshacerMovimiento(mech);

                assertSame(mech, origen.getUnidad());
                assertEquals(3, mech.guardarPasos());
            }
            else{
                assertEquals(1, faseJugador.obtenerAtaquesAnunciados().size());

                faseJugador.atacarConMech(mech, origen, objetivo);
            }
            juego.avanzarTurno();
        }

        assertFalse(juego.partidaEnCurso());
        assertTrue(juego.fueGanada());
        assertEquals(5, juego.numeroTurno());
        assertEquals(5, juego.getEnergiaRedElectrica());
        assertEquals(2, mech.getVidaActual());
        assertEquals(4, juego.cantidadVeksEliminados());
        assertTrue(juego.getTablero().obtenerVeks().isEmpty());

        assertThrows(IllegalStateException.class,
                ()-> juego.avanzarFase());
    }
}
