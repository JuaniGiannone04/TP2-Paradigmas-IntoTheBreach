package edu.fiuba.algo3.entrega_2;

import edu.fiuba.algo3.modelo.GeneradorDeJuego;
import edu.fiuba.algo3.modelo.GeneradorDeTablero;
import edu.fiuba.algo3.modelo.Juego;
import edu.fiuba.algo3.modelo.turno.GeneradorDeFases;
import edu.fiuba.algo3.modelo.ubicacion.Casilla;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.Assert.assertEquals;

public class GeneradorDeJuegoTest {

    @Test
    public void test01JuegoComienzaConTresMechsYTresVeks() {
        GeneradorDeJuego generador = new GeneradorDeJuego(
                new GeneradorDeTablero(),
                new GeneradorDeFases()
        );

        Juego juego = generador.crearJuego();

        assertEquals(64, juego.getTablero().obtenerCasillas().size());
        assertEquals(3, juego.getTablero().cantidadDeMechs());
        assertEquals(3, juego.getTablero().obtenerVeks().size());
        assertEquals(5, juego.getEnergiaRedElectrica());
    }

    @Test
    public void test02MechsComienzanConLaVidaYMovimientoCorrespondiente(){
        GeneradorDeJuego generador = new GeneradorDeJuego(new GeneradorDeTablero(), new GeneradorDeFases());

        Juego juego = generador.crearJuego();

        List<Casilla> casillas = juego.getTablero().obtenerCasillasConMechs();

        assertEquals(2, casillas.get(0).getUnidad().getVidaActual());
        assertEquals(3, casillas.get(1).getUnidad().getVidaActual());
        assertEquals(3, casillas.get(2).getUnidad().getVidaActual());

        for (Casilla casilla : casillas) {
            assertEquals(3, casilla.getUnidad().getMovimientoMaximo());
        }
    }
}
