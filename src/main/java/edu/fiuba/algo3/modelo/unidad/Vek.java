package edu.fiuba.algo3.modelo.unidad;

import edu.fiuba.algo3.modelo.arma.Arma;
import edu.fiuba.algo3.modelo.terreno.Terreno;
import edu.fiuba.algo3.modelo.turno.AtaqueAnunciado;
import edu.fiuba.algo3.modelo.ubicacion.Casilla;
import edu.fiuba.algo3.modelo.ubicacion.Celda;
import edu.fiuba.algo3.modelo.ubicacion.Direccion;

public abstract class Vek implements Unidad {
    private final int vidaMaxima;
    private int vidaActual;
    private Casilla casillaActual;
    private EstadoSalud estadoSalud ;
    private int movimientoMaximo;
    private final Arma arma;
    private final EstrategiaMovimiento estrategiaMovimiento;


    protected Vek(int vidaInicial, int movimientoMaximo, EstadoSalud estadoSalud,
                  Arma arma, EstrategiaMovimiento estrategiaMovimiento) {
        this.vidaMaxima = vidaInicial;
        this.vidaActual = vidaInicial;
        this.estadoSalud = estadoSalud;
        this.movimientoMaximo = movimientoMaximo;
        this.arma = arma;
        this.estrategiaMovimiento = estrategiaMovimiento;
    }

    public void asignarCasilla(Casilla casilla) {
        this.casillaActual = casilla;
    }

    @Override
    public void abandonarCasilla() {
        this.casillaActual = null;
    }

    public Casilla getCasillaActual() {
        return this.casillaActual;
    }

    @Override
    public void recibirDanio(int danio) {
        int danioFinal = this.estadoSalud.calcularDanioFinal(danio);
        this.vidaActual = Math.max(0, this.vidaActual - danioFinal);
    }

    protected void morir() {
        this.vidaActual = 0;
    }

    @Override
    public void aplicarEfectoAgua() {
        this.morir();
    }

    @Override
    public void aplicarEfectoAcido() {
        this.estadoSalud = this.estadoSalud.recibirAcido();

    }

    @Override
    public boolean puedeTransitar(Terreno terreno) {
        return this.estrategiaMovimiento.puedeTransitar(terreno);
    }

    @Override
    public boolean puedeAtravesar(Casilla casilla) {
        return this.estrategiaMovimiento.puedeAtravesar(casilla);
    }

    @Override
    public boolean puedeTerminarEn(Casilla casilla) {
        return this.estrategiaMovimiento.puedeTerminarEn(casilla);
    }

    @Override
    public boolean puedeDetenerseEn(Terreno terreno) {
        return this.estrategiaMovimiento.puedeDetenerseEn(terreno);
    }

    @Override
    public void atacar(Celda origen, Celda destino) {
        this.arma.atacar(origen, destino);
    }

    @Override
    public int getVidaActual() {
        return this.vidaActual;
    }

    @Override
    public int getVidaMaxima() {
        return this.vidaMaxima;
    }

    @Override
    public boolean estaContaminado() {
        return estadoSalud.estaContaminado();
    }

    public AtaqueAnunciado anunciaAtaque(Casilla origen) {
        for (Direccion direccion : Direccion.values()) {
            Celda vecina = origen.vecinaAl(direccion);
            if (vecina instanceof Casilla && ((Casilla) vecina).getUnidad() instanceof Mech) {
                return new AtaqueAnunciado(this, direccion);
            }
        }
        throw new IllegalStateException("El Vek no tiene un objetivo adyacente");
    }
    public Celda celdaAtacada(Direccion direccion) {
        if (this.casillaActual == null || direccion == null) {
            return null;
        }
        return this.casillaActual.vecinaAl(direccion);
    }
    public void moverse(Casilla origen, Casilla destino) {
        if (!this.puedeTerminarEn(destino)) {
            throw new IllegalStateException("El Vek no puede terminar su movimiento en esa casilla.");
        }
        origen.moverUnidadHacia(destino);
    }

    public int getMovimientoMaximo(){ return movimientoMaximo; }

    public boolean puedeAtacarDesde(Casilla origen, Casilla objetivo) {
        return this.arma.esObjetivoValido(origen, objetivo);
    }

    public abstract void aceptar(VisitanteVek visitante);


}