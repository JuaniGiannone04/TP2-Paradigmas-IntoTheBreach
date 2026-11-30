package edu.fiuba.algo3.modelo.turno;

import edu.fiuba.algo3.modelo.ubicacion.Casilla;
import edu.fiuba.algo3.modelo.unidad.Vek;

import java.util.Optional;

public class AparicionVek {

    private final Vek vek;
    private final Casilla casilla;

    public AparicionVek(Casilla casilla, Vek vek) {
        this.vek = vek;
        this.casilla = casilla;
    }

    public Casilla casillaMarcada() {
        return casilla;
    }

    public Optional<Vek> resolver(){
        if(casilla.estaOcupada()){
            casilla.recibirDanio(1);
            return Optional.empty();
        }
        casilla.colocarUnidad(vek);
        return Optional.of(vek);
    }
}


