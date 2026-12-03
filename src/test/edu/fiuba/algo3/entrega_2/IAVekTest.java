
package edu.fiuba.algo3.entrega_2;

import edu.fiuba.algo3.modelo.IA.DecisionVek;
import edu.fiuba.algo3.modelo.IA.IAVek;
import edu.fiuba.algo3.modelo.IA.PrioridadAcercamiento;
import edu.fiuba.algo3.modelo.IA.PrioridadVek;
import edu.fiuba.algo3.modelo.RedElectrica;
import edu.fiuba.algo3.modelo.arma.Punio;
import edu.fiuba.algo3.modelo.terreno.Acido;
import edu.fiuba.algo3.modelo.terreno.Agua;
import edu.fiuba.algo3.modelo.terreno.Edificio;
import edu.fiuba.algo3.modelo.terreno.Montana;
import edu.fiuba.algo3.modelo.terreno.Suelo;
import edu.fiuba.algo3.modelo.ubicacion.Casilla;
import edu.fiuba.algo3.modelo.ubicacion.Direccion;
import edu.fiuba.algo3.modelo.ubicacion.Tablero;
import edu.fiuba.algo3.modelo.unidad.Avispon;
import edu.fiuba.algo3.modelo.unidad.Luciernaga;
import edu.fiuba.algo3.modelo.unidad.Mech;
import edu.fiuba.algo3.modelo.unidad.Saltador;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

public class IAVekTest {

    @Test
    public void test01SaltadorAtacaEdificioAdyacente() {

        RedElectrica redElectrica = new RedElectrica(5);
        Saltador saltador = new Saltador();

        Casilla casillaSaltador = new Casilla(new Suelo());
        Casilla casillaEdificio = new Casilla(new Edificio(redElectrica));

        casillaSaltador.conectarVecina(
                Direccion.ESTE, casillaEdificio);

        casillaEdificio.conectarVecina(
                Direccion.OESTE, casillaSaltador);

        casillaSaltador.colocarUnidad(saltador);

        Tablero tablero = new Tablero(
                List.of(casillaSaltador, casillaEdificio));

        IAVek ia = new IAVek();

        DecisionVek decision = ia.decidir(tablero,saltador);

        assertNotNull(decision);
        assertSame(casillaSaltador, decision.getDestino());
        assertEquals(Direccion.ESTE, decision.getDireccionAtaque());
    }



    @Test
    public void test02SaltadorPriorizaEdificioSobreMech() {

        RedElectrica redElectrica = new RedElectrica(5);
        Saltador saltador = new Saltador();

        Casilla casillaSaltador = new Casilla(new Suelo());
        Casilla casillaEdificio = new Casilla(new Edificio(redElectrica));
        Casilla casillaMech = new Casilla(new Suelo());

        Mech mech = new Mech(new Punio(), 3);

        casillaSaltador.conectarVecina(
                Direccion.NORTE, casillaEdificio);
        casillaEdificio.conectarVecina(
                Direccion.SUR, casillaSaltador);

        casillaSaltador.conectarVecina(
                Direccion.ESTE, casillaMech);
        casillaMech.conectarVecina(
                Direccion.OESTE, casillaSaltador);

        casillaSaltador.colocarUnidad(saltador);
        casillaMech.colocarUnidad(mech);

        Tablero tablero = new Tablero(
                List.of(casillaSaltador, casillaEdificio, casillaMech));

        IAVek ia = new IAVek();

        DecisionVek decision = ia.decidir(tablero,saltador);

        assertNotNull(decision);
        assertSame(casillaSaltador, decision.getDestino());
        assertEquals(Direccion.NORTE, decision.getDireccionAtaque());
    }



    @Test
    public void test03SaltadorAtacaMechSiNoHayEdificios() {

        Saltador saltador = new Saltador();
        Mech mech = new Mech(new Punio(), 3);

        Casilla casillaSaltador = new Casilla(new Suelo());
        Casilla casillaMech = new Casilla(new Suelo());

        casillaSaltador.conectarVecina(
                Direccion.ESTE, casillaMech);

        casillaMech.conectarVecina(
                Direccion.OESTE, casillaSaltador);

        casillaSaltador.colocarUnidad(saltador);
        casillaMech.colocarUnidad(mech);

        Tablero tablero = new Tablero(
                List.of(casillaSaltador, casillaMech));

        IAVek ia = new IAVek();

        DecisionVek decision = ia.decidir(tablero,saltador);

        assertNotNull(decision);
        assertSame(casillaSaltador, decision.getDestino());
        assertEquals(Direccion.ESTE, decision.getDireccionAtaque());
    }



    @Test
    public void test04SaltadorSeAcercaAEdificioSiNoPuedeAtacar() {

        RedElectrica redElectrica = new RedElectrica(5);
        Saltador saltador = new Saltador();

        Casilla[] casillas = new Casilla[6];

        for (int i = 0; i < 5; i++) {
            casillas[i] = new Casilla(new Suelo());
        }

        casillas[5] = new Casilla(new Edificio(redElectrica));

        for (int i = 0; i < 5; i++) {
            casillas[i].conectarVecina(Direccion.ESTE, casillas[i + 1]);
            casillas[i + 1].conectarVecina(Direccion.OESTE, casillas[i]);
        }

        casillas[0].colocarUnidad(saltador);

        Tablero tablero = new Tablero(List.of(casillas));

        IAVek ia = new IAVek();

        DecisionVek decision = ia.decidir(tablero, saltador);

        assertNotNull(decision);
        assertSame(casillas[3], decision.getDestino());
        assertNull(decision.getDireccionAtaque());
    }



    @Test
    public void test05SaltadorSinObjetivosNoGeneraDecision() {

        Saltador saltador = new Saltador();

        Casilla casillaInicial = new Casilla(new Suelo());
        Casilla casillaVecina = new Casilla(new Suelo());

        casillaInicial.conectarVecina(
                Direccion.ESTE, casillaVecina);

        casillaVecina.conectarVecina(
                Direccion.OESTE, casillaInicial);

        casillaInicial.colocarUnidad(saltador);

        Tablero tablero = new Tablero(
                List.of(casillaInicial, casillaVecina));

        IAVek ia = new IAVek();

        DecisionVek decision = ia.decidir(tablero, saltador);

        assertNull(decision);
    }



    @Test
    public void test06SaltadorSeMueveParaAtacarEdificio() {

        RedElectrica redElectrica = new RedElectrica(5);
        Saltador saltador = new Saltador();

        Casilla[] casillas = new Casilla[4];

        for (int i = 0; i < 3; i++) {
            casillas[i] = new Casilla(new Suelo());
        }

        casillas[3] = new Casilla(new Edificio(redElectrica));

        for (int i = 0; i < 3; i++) {
            casillas[i].conectarVecina(
                    Direccion.ESTE, casillas[i + 1]);

            casillas[i + 1].conectarVecina(
                    Direccion.OESTE, casillas[i]);
        }

        casillas[0].colocarUnidad(saltador);

        Tablero tablero = new Tablero(List.of(casillas));

        IAVek ia = new IAVek();

        DecisionVek decision = ia.decidir(tablero, saltador);

        assertNotNull(decision);
        assertSame(casillas[2], decision.getDestino());
        assertEquals(Direccion.ESTE, decision.getDireccionAtaque());
    }



    @Test
    public void test07AvisponAtacaEdificioAdyacente() {

        RedElectrica redElectrica = new RedElectrica(5);
        Avispon avispon = new Avispon();

        Casilla casillaAvispon = new Casilla(new Suelo());
        Casilla casillaEdificio = new Casilla(new Edificio(redElectrica));

        casillaAvispon.conectarVecina(
                Direccion.ESTE, casillaEdificio);

        casillaEdificio.conectarVecina(
                Direccion.OESTE, casillaAvispon);

        casillaAvispon.colocarUnidad(avispon);

        Tablero tablero = new Tablero(
                List.of(casillaAvispon, casillaEdificio));

        IAVek ia = new IAVek();

        DecisionVek decision = ia.decidir(tablero, avispon);

        assertNotNull(decision);
        assertSame(casillaAvispon, decision.getDestino());
        assertEquals(Direccion.ESTE, decision.getDireccionAtaque());
    }



    @Test
    public void test08LuciernagaAtacaEdificioADistancia() {

        RedElectrica redElectrica = new RedElectrica(5);
        Luciernaga luciernaga = new Luciernaga();

        Casilla[] casillas = new Casilla[4];

        for (int i = 0; i < 3; i++) {
            casillas[i] = new Casilla(new Suelo());
        }

        casillas[3] = new Casilla(new Edificio(redElectrica));

        for (int i = 0; i < 3; i++) {
            casillas[i].conectarVecina(
                    Direccion.ESTE, casillas[i + 1]);

            casillas[i + 1].conectarVecina(
                    Direccion.OESTE, casillas[i]);
        }

        casillas[0].colocarUnidad(luciernaga);

        Tablero tablero = new Tablero(List.of(casillas));

        IAVek ia = new IAVek();

        DecisionVek decision = ia.decidir(tablero, luciernaga);

        assertNotNull(decision);
        assertSame(casillas[0], decision.getDestino());
        assertEquals(Direccion.ESTE, decision.getDireccionAtaque());
    }


    @Test
    public void test09LuciernagaNoAtacaEdificioBloqueado() {

        RedElectrica redElectrica = new RedElectrica(5);
        Luciernaga luciernaga = new Luciernaga();
        Mech mech = new Mech(new Punio(), 3);

        Casilla casillaLuciernaga = new Casilla(new Suelo());
        Casilla casillaMech = new Casilla(new Suelo());
        Casilla edificioBloqueado = new Casilla(new Edificio(redElectrica));
        Casilla edificioLibre = new Casilla(new Edificio(redElectrica));

        casillaLuciernaga.conectarVecina(
                Direccion.ESTE, casillaMech);
        casillaMech.conectarVecina(
                Direccion.OESTE, casillaLuciernaga);

        casillaMech.conectarVecina(
                Direccion.ESTE, edificioBloqueado);
        edificioBloqueado.conectarVecina(
                Direccion.OESTE, casillaMech);

        casillaLuciernaga.conectarVecina(
                Direccion.NORTE, edificioLibre);
        edificioLibre.conectarVecina(
                Direccion.SUR, casillaLuciernaga);

        casillaLuciernaga.colocarUnidad(luciernaga);
        casillaMech.colocarUnidad(mech);

        Tablero tablero = new Tablero(
                List.of(
                        casillaLuciernaga,
                        casillaMech,
                        edificioBloqueado,
                        edificioLibre
                )
        );

        IAVek ia = new IAVek();

        DecisionVek decision = ia.decidir(tablero, luciernaga);

        assertNotNull(decision);
        assertSame(casillaLuciernaga, decision.getDestino());
        assertEquals(Direccion.NORTE, decision.getDireccionAtaque());
    }


    @Test
    public void test10SaltadorSeAcercaAlEdificioMasCercano() {

        RedElectrica redElectrica = new RedElectrica(5);
        Saltador saltador = new Saltador();

        Casilla[] casillas = new Casilla[12];

        for (int i = 0; i < casillas.length; i++) {
            casillas[i] = new Casilla(new Suelo());
        }

        casillas[0] = new Casilla(new Edificio(redElectrica));
        casillas[11] = new Casilla(new Edificio(redElectrica));

        for (int i = 0; i < casillas.length - 1; i++) {
            casillas[i].conectarVecina(
                    Direccion.ESTE, casillas[i + 1]);

            casillas[i + 1].conectarVecina(
                    Direccion.OESTE, casillas[i]);
        }

        casillas[5].colocarUnidad(saltador);

        Tablero tablero = new Tablero(List.of(casillas));

        IAVek ia = new IAVek();

        DecisionVek decision = ia.decidir(tablero, saltador);

        assertNotNull(decision);
        assertSame(casillas[2], decision.getDestino());
        assertNull(decision.getDireccionAtaque());
    }


    @Test
    public void test11SaltadorNoAtraviesaCasillasOcupadas() {

        RedElectrica redElectrica = new RedElectrica(5);
        Saltador saltador = new Saltador();
        Mech mech = new Mech(new Punio(), 3);

        Casilla[] casillas = new Casilla[6];

        for (int i = 0; i < 5; i++) {
            casillas[i] = new Casilla(new Suelo());
        }

        casillas[5] = new Casilla(new Edificio(redElectrica));

        for (int i = 0; i < 5; i++) {
            casillas[i].conectarVecina(
                    Direccion.ESTE, casillas[i + 1]);

            casillas[i + 1].conectarVecina(
                    Direccion.OESTE, casillas[i]);
        }

        casillas[0].colocarUnidad(saltador);
        casillas[1].colocarUnidad(mech);

        Tablero tablero = new Tablero(List.of(casillas));

        List<Casilla> alcanzables = new ArrayList<>(
                tablero.casillasAlcanzablesDesde(
                        casillas[0],
                        saltador,
                        saltador.getMovimientoMaximo()
                )
        );

        assertTrue(alcanzables.isEmpty());

        alcanzables.add(casillas[0]);

        PrioridadAcercamiento prioridad =
                new PrioridadAcercamiento(null);

        DecisionVek decision =
                prioridad.evaluar(saltador, tablero, alcanzables);

        assertTrue(decision == null ||
                decision.getDestino() == casillas[0]);
    }

    @Test
    public void test12IAUtilizaLaPrioridadRecibida(){
        Saltador saltador = new Saltador();

        Casilla origen = new Casilla(new Suelo());
        origen.colocarUnidad(saltador);

        Tablero tablero = new Tablero(List.of(origen));

        PrioridadVek prioridad = mock(PrioridadVek.class);
        DecisionVek esperada = new DecisionVek(origen, null);

        when(prioridad.evaluar(saltador,tablero, List.of(origen))).thenReturn(esperada);

        IAVek ia = new IAVek(prioridad);

        assertSame(esperada, ia.decidir(tablero, saltador));
    }

    @Test
    public void test13SaltadorNoTerminaMovimientoVoluntarioEnAguaParaAtacarEdificio() {
        RedElectrica redElectrica = new RedElectrica(5);
        Saltador saltador = new Saltador();

        Casilla origen = new Casilla(new Suelo());
        Casilla agua = new Casilla(new Agua());
        Casilla edificio = new Casilla(new Edificio(redElectrica));

        origen.conectarVecina(Direccion.ESTE, agua);
        agua.conectarVecina(Direccion.OESTE, origen);
        agua.conectarVecina(Direccion.ESTE, edificio);
        edificio.conectarVecina(Direccion.OESTE, agua);

        origen.colocarUnidad(saltador);

        Tablero tablero = new Tablero(List.of(origen, agua, edificio));
        IAVek ia = new IAVek();

        DecisionVek decision = ia.decidir(tablero, saltador);

        assertNull(decision);
    }

    @Test
    public void test14SaltadorNoTerminaMovimientoVoluntarioEnAcidoParaAtacarEdificio() {
        RedElectrica redElectrica = new RedElectrica(5);
        Saltador saltador = new Saltador();

        Casilla origen = new Casilla(new Suelo());
        Casilla acido = new Casilla(new Acido());
        Casilla edificio = new Casilla(new Edificio(redElectrica));

        origen.conectarVecina(Direccion.ESTE, acido);
        acido.conectarVecina(Direccion.OESTE, origen);
        acido.conectarVecina(Direccion.ESTE, edificio);
        edificio.conectarVecina(Direccion.OESTE, acido);

        origen.colocarUnidad(saltador);

        Tablero tablero = new Tablero(List.of(origen, acido, edificio));
        IAVek ia = new IAVek();

        DecisionVek decision = ia.decidir(tablero, saltador);

        assertNull(decision);
    }

    @Test
    public void test15LuciernagaNoTerminaMovimientoVoluntarioEnAguaNiAcido() {
        RedElectrica redElectrica = new RedElectrica(5);
        Luciernaga luciernaga = new Luciernaga();

        Casilla origen = new Casilla(new Suelo());
        Casilla agua = new Casilla(new Agua());
        Casilla acido = new Casilla(new Acido());
        Casilla sueloSeguro = new Casilla(new Suelo());
        Casilla edificioNorte = new Casilla(new Edificio(redElectrica));
        Casilla edificioSur = new Casilla(new Edificio(redElectrica));
        Casilla edificioOeste = new Casilla(new Edificio(redElectrica));

        origen.conectarVecina(Direccion.NORTE, agua);
        agua.conectarVecina(Direccion.SUR, origen);
        agua.conectarVecina(Direccion.ESTE, edificioNorte);
        edificioNorte.conectarVecina(Direccion.OESTE, agua);

        origen.conectarVecina(Direccion.SUR, acido);
        acido.conectarVecina(Direccion.NORTE, origen);
        acido.conectarVecina(Direccion.ESTE, edificioSur);
        edificioSur.conectarVecina(Direccion.OESTE, acido);

        origen.conectarVecina(Direccion.OESTE, sueloSeguro);
        sueloSeguro.conectarVecina(Direccion.ESTE, origen);
        sueloSeguro.conectarVecina(Direccion.NORTE, edificioOeste);
        edificioOeste.conectarVecina(Direccion.SUR, sueloSeguro);

        origen.colocarUnidad(luciernaga);

        Tablero tablero = new Tablero(List.of(origen, agua, acido, sueloSeguro, edificioNorte, edificioSur, edificioOeste));
        IAVek ia = new IAVek();

        DecisionVek decision = ia.decidir(tablero, luciernaga);

        assertNotNull(decision);
        assertSame(sueloSeguro, decision.getDestino());
        assertEquals(Direccion.NORTE, decision.getDireccionAtaque());
    }

    @Test
    public void test16SaltadorPuedeAtravesarAguaParaLlegarASueloYAtacarEdificio() {
        RedElectrica redElectrica = new RedElectrica(5);
        Saltador saltador = new Saltador();

        Casilla origen = new Casilla(new Suelo());
        Casilla agua = new Casilla(new Agua());
        Casilla sueloDestino = new Casilla(new Suelo());
        Casilla edificio = new Casilla(new Edificio(redElectrica));

        origen.conectarVecina(Direccion.ESTE, agua);
        agua.conectarVecina(Direccion.OESTE, origen);
        agua.conectarVecina(Direccion.ESTE, sueloDestino);
        sueloDestino.conectarVecina(Direccion.OESTE, agua);
        sueloDestino.conectarVecina(Direccion.ESTE, edificio);
        edificio.conectarVecina(Direccion.OESTE, sueloDestino);

        origen.colocarUnidad(saltador);

        Tablero tablero = new Tablero(List.of(origen, agua, sueloDestino, edificio));
        IAVek ia = new IAVek();

        DecisionVek decision = ia.decidir(tablero, saltador);

        assertNotNull(decision);
        assertSame(sueloDestino, decision.getDestino());
        assertEquals(Direccion.ESTE, decision.getDireccionAtaque());
    }

    @Test
    public void test17AvisponVuelaSobreMontanaYUnidadOcupadaParaAtacarEdificio() {
        RedElectrica redElectrica = new RedElectrica(5);
        Avispon avispon = new Avispon();
        Mech mech = new Mech(new Punio(), 3);

        Casilla origen = new Casilla(new Suelo());
        Casilla montana = new Casilla(new Montana());
        Casilla casillaOcupada = new Casilla(new Suelo());
        Casilla sueloLibre = new Casilla(new Suelo());
        Casilla edificio = new Casilla(new Edificio(redElectrica));

        origen.conectarVecina(Direccion.ESTE, montana);
        montana.conectarVecina(Direccion.OESTE, origen);
        montana.conectarVecina(Direccion.ESTE, casillaOcupada);
        casillaOcupada.conectarVecina(Direccion.OESTE, montana);
        casillaOcupada.conectarVecina(Direccion.ESTE, sueloLibre);
        sueloLibre.conectarVecina(Direccion.OESTE, casillaOcupada);
        sueloLibre.conectarVecina(Direccion.ESTE, edificio);
        edificio.conectarVecina(Direccion.OESTE, sueloLibre);

        origen.colocarUnidad(avispon);
        casillaOcupada.colocarUnidad(mech);

        Tablero tablero = new Tablero(List.of(origen, montana, casillaOcupada, sueloLibre, edificio));
        IAVek ia = new IAVek();

        DecisionVek decision = ia.decidir(tablero, avispon);

        assertNotNull(decision);
        assertSame(sueloLibre, decision.getDestino());
        assertEquals(Direccion.ESTE, decision.getDireccionAtaque());
    }

    @Test
    public void test18AvisponNoTerminaMovimientoSobreMontanaEdificioNiCasillaOcupada() {
        RedElectrica redElectrica = new RedElectrica(5);
        Avispon avispon = new Avispon();
        Mech mech = new Mech(new Punio(), 3);

        Casilla origen = new Casilla(new Suelo());
        Casilla montana = new Casilla(new Montana());
        Casilla edificio = new Casilla(new Edificio(redElectrica));
        Casilla ocupada = new Casilla(new Suelo());
        Casilla agua = new Casilla(new Agua());
        Casilla acido = new Casilla(new Acido());
        Casilla sueloLibre = new Casilla(new Suelo());

        origen.conectarVecina(Direccion.NORTE, montana);
        montana.conectarVecina(Direccion.SUR, origen);
        origen.conectarVecina(Direccion.SUR, edificio);
        edificio.conectarVecina(Direccion.NORTE, origen);
        origen.conectarVecina(Direccion.OESTE, ocupada);
        ocupada.conectarVecina(Direccion.ESTE, origen);
        origen.conectarVecina(Direccion.ESTE, agua);
        agua.conectarVecina(Direccion.OESTE, origen);
        agua.conectarVecina(Direccion.ESTE, acido);
        acido.conectarVecina(Direccion.OESTE, agua);
        acido.conectarVecina(Direccion.ESTE, sueloLibre);
        sueloLibre.conectarVecina(Direccion.OESTE, acido);

        origen.colocarUnidad(avispon);
        ocupada.colocarUnidad(mech);

        Tablero tablero = new Tablero(List.of(origen, montana, edificio, ocupada, agua, acido, sueloLibre));

        List<Casilla> alcanzables = tablero.casillasAlcanzablesDesde(origen, avispon, avispon.getMovimientoMaximo());

        assertFalse(alcanzables.contains(montana));
        assertFalse(alcanzables.contains(edificio));
        assertFalse(alcanzables.contains(ocupada));
        assertTrue(alcanzables.contains(agua));
        assertTrue(alcanzables.contains(acido));
        assertTrue(alcanzables.contains(sueloLibre));
    }

    @Test
    public void test19AvisponPuedeTerminarEnAguaOAcidoParaAtacarEdificioSinSufrirEfectos() {
        RedElectrica redElectrica = new RedElectrica(5);
        Avispon avisponAgua = new Avispon();
        Casilla origenAgua = new Casilla(new Suelo());
        Casilla agua = new Casilla(new Agua());
        Casilla edificio1 = new Casilla(new Edificio(redElectrica));

        origenAgua.conectarVecina(Direccion.ESTE, agua);
        agua.conectarVecina(Direccion.OESTE, origenAgua);
        agua.conectarVecina(Direccion.ESTE, edificio1);
        edificio1.conectarVecina(Direccion.OESTE, agua);
        origenAgua.colocarUnidad(avisponAgua);

        Tablero tableroAgua = new Tablero(List.of(origenAgua, agua, edificio1));
        DecisionVek decisionAgua = new IAVek().decidir(tableroAgua, avisponAgua);

        assertNotNull(decisionAgua);
        assertSame(agua, decisionAgua.getDestino());
        avisponAgua.moverse(origenAgua, agua);
        assertEquals(2, avisponAgua.getVidaActual());

        Avispon avisponAcido = new Avispon();
        Casilla origenAcido = new Casilla(new Suelo());
        Casilla acido = new Casilla(new Acido());
        Casilla edificio2 = new Casilla(new Edificio(redElectrica));

        origenAcido.conectarVecina(Direccion.ESTE, acido);
        acido.conectarVecina(Direccion.OESTE, origenAcido);
        acido.conectarVecina(Direccion.ESTE, edificio2);
        edificio2.conectarVecina(Direccion.OESTE, acido);
        origenAcido.colocarUnidad(avisponAcido);

        Tablero tableroAcido = new Tablero(List.of(origenAcido, acido, edificio2));
        DecisionVek decisionAcido = new IAVek().decidir(tableroAcido, avisponAcido);

        assertNotNull(decisionAcido);
        assertSame(acido, decisionAcido.getDestino());
        avisponAcido.moverse(origenAcido, acido);
        assertFalse(avisponAcido.estaContaminado());
    }

    @Test
    public void test20VekTerrestreEmpujadoAlAguaMuereYEmpujadoAlAcidoSeContamina() {
        Saltador saltadorAgua = new Saltador();
        Casilla suelo1 = new Casilla(new Suelo());
        Casilla agua = new Casilla(new Agua());
        suelo1.conectarVecina(Direccion.ESTE, agua);
        suelo1.colocarUnidad(saltadorAgua);

        assertFalse(saltadorAgua.puedeTerminarEn(agua));
        suelo1.empujarUnidadInterna(Direccion.ESTE);
        assertEquals(0, saltadorAgua.getVidaActual());
        assertFalse(agua.estaOcupada());

        Saltador saltadorAcido = new Saltador();
        Casilla suelo2 = new Casilla(new Suelo());
        Casilla acido = new Casilla(new Acido());
        suelo2.conectarVecina(Direccion.ESTE, acido);
        suelo2.colocarUnidad(saltadorAcido);

        assertFalse(saltadorAcido.puedeTerminarEn(acido));
        suelo2.empujarUnidadInterna(Direccion.ESTE);
        assertTrue(saltadorAcido.estaContaminado());
        assertSame(saltadorAcido, acido.getUnidad());
    }

}
