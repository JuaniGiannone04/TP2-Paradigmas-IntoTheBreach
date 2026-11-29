package edu.fiuba.algo3.modelo;

import edu.fiuba.algo3.modelo.partida.EnCurso;
import edu.fiuba.algo3.modelo.turno.FaseVek;
import edu.fiuba.algo3.modelo.turno.Turno;
import edu.fiuba.algo3.modelo.ubicacion.Tablero;

public class GeneradorDeJuego {

    private final int ENERGIAINICIAL = 5;
    private final GeneradorDeTablero generadorDeTablero;

    public GeneradorDeJuego(GeneradorDeTablero generadorDeTablero) {
        this.generadorDeTablero = generadorDeTablero;
    }

    public Juego crearJuego(){
        RedElectrica redElectrica = new RedElectrica(ENERGIAINICIAL);
        Tablero tablero = generadorDeTablero.crearTablero(redElectrica);
        Turno turno = new Turno(tablero, new FaseVek());

        return new Juego(tablero, redElectrica, turno, new EnCurso());
    }
}
