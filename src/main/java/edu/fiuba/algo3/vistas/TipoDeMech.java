package edu.fiuba.algo3.vistas;


public enum TipoDeMech {
    PUNIO("/punio.png",65),
    ARTILLERIA("/artilleria.png",65),
    CANION("/canion.png",60);

    private String ruta;
    private int ancho;


    TipoDeMech(String ruta,int ancho) {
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