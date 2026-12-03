package edu.fiuba.algo3.vistas;

import javafx.geometry.Bounds;
import javafx.scene.Node;
import javafx.scene.input.MouseEvent;

import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import java.net.URL;

public class ReproductorSonido {
    private final Clip clip;

    public ReproductorSonido(String rutaRecurso) {
        this.clip = cargarClip(rutaRecurso);
    }

    private Clip cargarClip(String ruta) {
        URL url = getClass().getResource(ruta);
        if (url == null) {
            throw new IllegalArgumentException("No se encontró el archivo de sonido: " + ruta);
        }
        try (AudioInputStream audioStream = AudioSystem.getAudioInputStream(url)) {
            Clip clipCargado = AudioSystem.getClip();
            clipCargado.open(audioStream);
            return clipCargado;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public void reproducir() {
        if (clip != null) {
            if (clip.isRunning()) {
                clip.stop();
            }
            clip.setFramePosition(0);
            clip.start();
        }
    }

    public void vincularClickEnEscena(Node nodo) {
        nodo.sceneProperty().addListener((obs, escenaAnterior, escenaNueva) -> {
            if (escenaNueva != null) {
                escenaNueva.addEventFilter(MouseEvent.MOUSE_CLICKED, event -> {
                    if (!nodo.isVisible() || nodo.getScene() == null) {
                        return;
                    }
                    Bounds boundsEnEscena = nodo.localToScene(nodo.getBoundsInLocal());
                    if (boundsEnEscena.contains(event.getSceneX(), event.getSceneY())) {
                        reproducir();
                    }
                });
            }
        });
    }
}