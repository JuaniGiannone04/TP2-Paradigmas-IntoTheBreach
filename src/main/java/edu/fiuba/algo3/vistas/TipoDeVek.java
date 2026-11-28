package edu.fiuba.algo3.vistas;

public enum TipoDeVek {
    SALTADOR("/saltador.png", 70, false),
    LUCIERNAGA("/luciernaga.png", 67, true),
    AVISPON("/avispon.png", 58, true);

    private  String ruta;
    private  int ancho;
    private  boolean seAnimaEnReposo;

    TipoDeVek(String ruta, int ancho, boolean seAnimaEnReposo) {
        this.ruta = ruta;
        this.ancho = ancho;
        this.seAnimaEnReposo = seAnimaEnReposo;
    }

    String ruta() { return ruta; }
    int ancho() { return ancho; }
    boolean seAnimaEnReposo() { return seAnimaEnReposo; }
}


