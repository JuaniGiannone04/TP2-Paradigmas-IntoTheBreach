package edu.fiuba.algo3.vistas;

public enum TipoDeMech {
    PUNIO("/imagenes/unidades/punio.png", 65),
    ARTILLERIA("/imagenes/unidades/artilleria.png", 65),
    CANION("/imagenes/unidades/canion.png", 60);

    private final String ruta;
    private final int ancho;

    TipoDeMech(String ruta, int ancho) {
        this.ruta = ruta;
        this.ancho = ancho;
    }

    String ruta() {
        return ruta;
    }

    int ancho() {
        return ancho;
    }
}