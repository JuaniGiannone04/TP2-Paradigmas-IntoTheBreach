package edu.fiuba.algo3.vistas;

public enum TipoDeVek {
    SALTADOR("/imagenes/unidades/saltador.png", 52, 120.0 / 1402, 344.0 / 1122, 1124.0 / 1402, 640.0 / 1122, false),
    LUCIERNAGA("/imagenes/unidades/luciernaga.png", 44, 48.0 / 1230, 84.0 / 1278, 1068.0 / 1230, 1040.0 / 1278, true),
    AVISPON("/imagenes/unidades/avispon.png", 42, 16.0 / 1103, 16.0 / 1114, 1084.0 / 1103, 1092.0 / 1114, true);

    private final String ruta;
    private final int ancho;
    private final double rx;
    private final double ry;
    private final double rw;
    private final double rh;
    private final boolean seAnimaEnReposo;

    TipoDeVek(String ruta, int ancho, double rx, double ry, double rw, double rh, boolean seAnimaEnReposo) {
        this.ruta = ruta;
        this.ancho = ancho;
        this.rx = rx;
        this.ry = ry;
        this.rw = rw;
        this.rh = rh;
        this.seAnimaEnReposo = seAnimaEnReposo;
    }

    String ruta() { return ruta; }
    int ancho() { return ancho; }
    double rx() { return rx; }
    double ry() { return ry; }
    double rw() { return rw; }
    double rh() { return rh; }
    boolean seAnimaEnReposo() { return seAnimaEnReposo; }
}