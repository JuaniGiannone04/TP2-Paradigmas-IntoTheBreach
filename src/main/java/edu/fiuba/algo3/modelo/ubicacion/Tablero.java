package edu.fiuba.algo3.modelo.ubicacion;

import edu.fiuba.algo3.modelo.terreno.Edificio;
import edu.fiuba.algo3.modelo.unidad.Mech;
import edu.fiuba.algo3.modelo.unidad.Unidad;
import edu.fiuba.algo3.modelo.unidad.Vek;

import java.util.*;

public class Tablero {
    private final List<Casilla> casillas;
    private final int cantidadInicialDeEdificios;
    private final List<Vek> veksRegistrados;

    public Tablero(List<Casilla> casillas) {
        this.casillas = casillas;
        this.cantidadInicialDeEdificios = cantidadDeEdificios();
        this.veksRegistrados = new ArrayList<>(this.obtenerVeks());
    }

    public int cantidadInicialDeEdificios() {
        return this.cantidadInicialDeEdificios;
    }
    public List<Casilla> casillasAlcanzablesDesde(Casilla origen) {
        if (!origen.estaOcupada()) {
            return Collections.emptyList();
        }
        Unidad unidad = origen.getUnidad();
        return this.casillasAlcanzablesDesde(origen, unidad, unidad.getMovimientoMaximo());
    }
    public List<Casilla> casillasAlcanzablesDesde(
            Casilla origen, Unidad unidad, int alcance) {

        return new ArrayList<>(
                caminosAlcanzablesDesde(origen, unidad, alcance).keySet()
        );
    }

    private Map<Casilla, List<Direccion>> caminosAlcanzablesDesde(
            Casilla origen, Unidad unidad, int alcance) {

        Map<Casilla, List<Direccion>> visitados = new LinkedHashMap<>();
        Map<Casilla, List<Direccion>> destinosValidos = new LinkedHashMap<>();
        Queue<Casilla> pendientes = new ArrayDeque<>();

        visitados.put(origen, List.of());
        pendientes.add(origen);

        while (!pendientes.isEmpty()) {
            Casilla actual = pendientes.remove();
            List<Direccion> camino = visitados.get(actual);

            if (camino.size() >= alcance) {
                continue;
            }

            for (Direccion direccion : Direccion.values()) {
                Celda vecina = actual.vecinaAl(direccion);

                if (!(vecina instanceof Casilla)) {
                    continue;
                }

                Casilla siguiente = (Casilla) vecina;

                if (visitados.containsKey(siguiente)) {
                    continue;
                }

                boolean puedeAtravesar = siguiente.puedeSerAtravesadaPor(unidad);
                boolean puedeTerminar = siguiente.puedeTerminarMovimiento(unidad);

                if (!puedeAtravesar && !puedeTerminar) {
                    continue;
                }

                List<Direccion> nuevoCamino = new ArrayList<>(camino);
                nuevoCamino.add(direccion);

                visitados.put(siguiente, nuevoCamino);

                if (puedeTerminar) {
                    destinosValidos.put(siguiente, nuevoCamino);
                }

                if (puedeAtravesar) {
                    pendientes.add(siguiente);
                }
            }
        }

        return destinosValidos;
    }

    public Optional<List<Direccion>> caminoHasta(
            Casilla origen, Casilla destino) {

        if (!origen.estaOcupada()) {
            return Optional.empty();
        }

        Unidad unidad = origen.getUnidad();

        return Optional.ofNullable(
                caminosAlcanzablesDesde(
                        origen, unidad, unidad.guardarPasos()
                ).get(destino)
        );
    }

    public Casilla getCasillaInicial() {
        return this.casillas.get(0);
    }

    public Optional<Casilla> buscarCasillaDe(Unidad unidad) {
        for (Casilla casilla : this.casillas) {
            if (casilla.contieneUnidad(unidad)) {
                return Optional.of(casilla);
            }
        }

        return Optional.empty();
    }

    public List<Casilla> obtenerCasillasConEdificios() {
        List<Casilla> edificios = new ArrayList<>();

        for (Casilla casilla : this.casillas) {
            if (casilla.getTerreno() instanceof Edificio) {
                edificios.add(casilla);
            }
        }

        return edificios;
    }

    public List<Casilla> obtenerCasillasConMechs() {
        List<Casilla> casillasConMechs = new ArrayList<>();

        for (Casilla casilla : this.casillas) {
            if (casilla.getUnidad() instanceof Mech) {
                casillasConMechs.add(casilla);
            }
        }

        return casillasConMechs;
    }
    public List<Casilla> obtenerCasillas() {
        return Collections.unmodifiableList(this.casillas);
    }
    public int cantidadDeMechs() {
        return obtenerCasillasConMechs().size();
    }

    // BFS PARA CALCULAR LA DISTANCIA ENTRE 2 CASILLAS (INDEPENDIENTE DE CUANTO PUEDA MOVERSE EL VEK)
    public int distanciaEntre(Casilla origen, Casilla destino) {

        Queue<Casilla> pendientes = new ArrayDeque<>();
        Map<Casilla, Integer> distancias = new HashMap<>();

        pendientes.add(origen);
        distancias.put(origen, 0);

        while (!pendientes.isEmpty()) {
            Casilla actual = pendientes.remove();
            int pasos = distancias.get(actual);

            if (actual == destino) {
                return pasos;
            }

            for (Direccion direccion : Direccion.values()) {
                Celda vecina = actual.vecinaAl(direccion);

                if (!(vecina instanceof Casilla)) {
                    continue;
                }

                Casilla siguiente = (Casilla) vecina;

                if (distancias.containsKey(siguiente)) {
                    continue;
                }

                distancias.put(siguiente, pasos + 1);
                pendientes.add(siguiente);
            }
        }

        return Integer.MAX_VALUE;
    }

    public void registrarVek(Vek vek) {
        if(!this.veksRegistrados.contains(vek)) {
            this.veksRegistrados.add(vek);
        }
    }

    public int cantidadDeVeksEliminados() {
        int cantidad = 0;
        for (Vek vek : this.veksRegistrados) {
            if(vek.getVidaActual() == 0){
                cantidad++;
            }
        }
        return cantidad;
    }

    public List<Vek> obtenerVeks() {
        List<Vek> veks = new ArrayList<>();

        for(Casilla casilla : this.casillas) {
            if(casilla.getUnidad() instanceof Vek){
                veks.add((Vek) casilla.getUnidad());
            }
        }
        return veks;
    }

    public int cantidadDeEdificios() {
        return obtenerCasillasConEdificios().size();
    }

    public List<Casilla> objetivosValidosDe(Mech mech){
        List<Casilla> objetivosValidos = new ArrayList<>();

        Optional<Casilla> origen = this.buscarCasillaDe(mech);

        if(origen.isEmpty()){
            return objetivosValidos;
        }

        for(Casilla destino : this.casillas){
            if(mech.esObbjetivoValido(origen.get(), destino)){
                objetivosValidos.add(destino);
            }
        }
        return objetivosValidos;
    }
}