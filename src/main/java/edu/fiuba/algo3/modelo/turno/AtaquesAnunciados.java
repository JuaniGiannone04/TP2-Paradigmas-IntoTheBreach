package edu.fiuba.algo3.modelo.turno;

import java.util.List;

public class AtaquesAnunciados {
    private final List<AtaqueAnunciado> ataques;

    public AtaquesAnunciados(List<AtaqueAnunciado> ataques){
        this.ataques = ataques;
    }

    public void registrar(AtaqueAnunciado ataque){
        ataques.add(ataque);
    }

    public List<AtaqueAnunciado> obtenerAtaques(){
        return List.copyOf(ataques);
    }

    public void resolver(){
        for(AtaqueAnunciado ataque : ataques){
            ataque.ejecutar();
        }

        ataques.clear();
    }
}
