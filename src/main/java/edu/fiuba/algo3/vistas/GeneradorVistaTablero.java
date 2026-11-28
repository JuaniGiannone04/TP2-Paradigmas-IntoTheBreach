package edu.fiuba.algo3.vistas;

import edu.fiuba.algo3.controllers.ControladorCasilla;
import edu.fiuba.algo3.controllers.ControladorTablero;
import edu.fiuba.algo3.modelo.ubicacion.Casilla;
import edu.fiuba.algo3.modelo.ubicacion.Tablero;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class GeneradorVistaTablero {
    private static final int DIMENSION = 8;

    public ControladorTablero generar(Tablero tablero) {
        List<Casilla> casillas = tablero.obtenerCasillas();
        List<VistaCasilla> vistas = new ArrayList<>();
        Map<Casilla, ControladorCasilla> controladores = new LinkedHashMap<>();

        for (int i = 0; i < casillas.size(); i++) {
            int fila = i / DIMENSION;
            int columna = i % DIMENSION;
            Casilla casillaModelo = casillas.get(i);

            VistaCasilla vistaCasilla = new VistaCasilla(fila, columna);
            ControladorCasilla controlador = new ControladorCasilla(casillaModelo, vistaCasilla);

            vistas.add(vistaCasilla);
            controladores.put(casillaModelo, controlador);
        }

        VistaTablero vistaTablero = new VistaTablero(vistas);
        return new ControladorTablero(tablero, vistaTablero, controladores);
    }
}