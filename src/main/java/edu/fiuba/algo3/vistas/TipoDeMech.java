package edu.fiuba.algo3.vistas;

public enum TipoDeMech {
    PUNIO("/imagenes/unidades/punio.png", 34, 228.0 / 1024, 156.0 / 1024, 608.0 / 1024, 808.0 / 1024),
    ARTILLERIA("/imagenes/unidades/artilleria.png", 40, 200.0 / 1024, 168.0 / 1024, 656.0 / 1024, 728.0 / 1024),
    CANION("/imagenes/unidades/canion.png", 34, 260.0 / 1231, 48.0 / 1150, 768.0 / 1231, 1092.0 / 1150);

    private final String ruta;
    private final int ancho;
    private final double rx;
    private final double ry;
    private final double rw;
    private final double rh;

    TipoDeMech(String ruta, int ancho, double rx, double ry, double rw, double rh) {
        this.ruta = ruta;
        this.ancho = ancho;
        this.rx = rx;
        this.ry = ry;
        this.rw = rw;
        this.rh = rh;
    }

    String ruta() { return ruta; }
    int ancho() { return ancho; }
    double rx() { return rx; }
    double ry() { return ry; }
    double rw() { return rw; }
    double rh() { return rh; }
}