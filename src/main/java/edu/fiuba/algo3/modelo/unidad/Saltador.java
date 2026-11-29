package edu.fiuba.algo3.modelo.unidad;

import edu.fiuba.algo3.modelo.arma.GolpeCuerpoACuerpo;
import edu.fiuba.algo3.modelo.arma.ProyectilRecto;
import edu.fiuba.algo3.modelo.terreno.Terreno;
import edu.fiuba.algo3.modelo.ubicacion.Celda;
import edu.fiuba.algo3.modelo.ubicacion.Casilla;
import edu.fiuba.algo3.modelo.ubicacion.Direccion;

public class Saltador extends Vek {

    public Saltador(){
        this(new Sano());
    }

    public Saltador(EstadoSalud estadoSalud) {
        super(2, 3, estadoSalud);
    }

    @Override
    public boolean puedeAtacarDesde(Casilla origen, Casilla objetivo) {
        return origen.esAdyacenteA(objetivo);
    }

    @Override
    public void aplicarEfectoAgua() {
        this.recibirDanio(this.getVidaActual());
    }

    @Override
    public void atacar(Celda origen, Celda destino) {
        if (!origen.esAdyacenteA(destino)) {
            throw new IllegalArgumentException("El Saltador solo puede atacar casillas adyacentes");
        }
        Direccion direccion = origen.direccionHacia(destino);
        origen.propagar(direccion, new GolpeCuerpoACuerpo(direccion, 2));
    }
    @Override
    public boolean puedeTransitar(Terreno terreno) {
        return terreno.esTransitablePorTerrestre();
    }


}