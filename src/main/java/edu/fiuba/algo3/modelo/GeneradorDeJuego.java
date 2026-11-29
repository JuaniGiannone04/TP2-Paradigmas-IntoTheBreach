package edu.fiuba.algo3.modelo;

import edu.fiuba.algo3.modelo.partida.EnCurso;
import edu.fiuba.algo3.modelo.turno.Emergencia;
import edu.fiuba.algo3.modelo.turno.FaseVek;
import edu.fiuba.algo3.modelo.turno.GeneradorDeFases;
import edu.fiuba.algo3.modelo.turno.Turno;
import edu.fiuba.algo3.modelo.ubicacion.Tablero;

public class GeneradorDeJuego {

    private final int ENERGIAINICIAL = 5;
    private final GeneradorDeTablero generadorDeTablero;
    private final GeneradorDeFases generadorDeFases;

    public GeneradorDeJuego(GeneradorDeTablero generadorDeTablero, GeneradorDeFases generadorDeFases) {
        this.generadorDeTablero = generadorDeTablero;
        this.generadorDeFases = generadorDeFases;
    }

    public Juego crearJuego(){
        RedElectrica redElectrica = new RedElectrica(ENERGIAINICIAL);

        Tablero tablero = generadorDeTablero.crearTablero(redElectrica);

        Emergencia emergencia = generadorDeTablero.crearEmergencia(tablero);

        Turno turno = new Turno(tablero, generadorDeFases.generarFases(emergencia));

        return new Juego(tablero, redElectrica, turno, new EnCurso());
    }
}
