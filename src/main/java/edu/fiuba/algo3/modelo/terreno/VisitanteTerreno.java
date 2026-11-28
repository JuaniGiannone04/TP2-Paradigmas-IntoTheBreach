package edu.fiuba.algo3.modelo.terreno;

public interface VisitanteTerreno {
    void visitarSuelo();
    void visitarMontana();
    void visitarEdificio();
    void visitarAgua();
    void visitarAcido();
}