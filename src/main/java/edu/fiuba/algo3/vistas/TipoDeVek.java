package edu.fiuba.algo3.vistas;

public enum TipoDeVek {
    SALTADOR("/imagenes/unidades/saltador.png", 65, false),
    LUCIERNAGA("/imagenes/unidades/luciernaga.png", 67, true),
    AVISPON("/imagenes/unidades/avispon.png", 58, true);

    private final String ruta;
    private final int ancho;
    private final boolean seAnimaEnReposo;

    TipoDeVek(String ruta, int ancho, boolean seAnimaEnReposo) {
        this.ruta = ruta;
        this.ancho = ancho;
        this.seAnimaEnReposo = seAnimaEnReposo;
    }

    String ruta() { return ruta; }
    int ancho() { return ancho; }
    boolean seAnimaEnReposo() { return seAnimaEnReposo; }
}