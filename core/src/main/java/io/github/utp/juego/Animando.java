package io.github.utp.juego;

import io.github.utp.juego.Animaciones.Animacion;
import io.github.utp.sistemas.Textura;

public class Animando {
    private Animacion animacionActual = null;
    private int frameActual = 0;

    private Animaciones animaciones;

    private float contadorTiempo = 1.0f;
    private boolean reproduciendo = false;
    private boolean bucle = false;
    private Textura textura;
    private ObservadorAnimando observador;

    public Animando(
        Animaciones animaciones,
        ObservadorAnimando observadorAnimando
    ) {
        this.animaciones = animaciones;
        this.observador = observadorAnimando;
    }

    public boolean reproducir(String nombreAnimacion) {
        Animacion animacion = animaciones.getAnimacion(nombreAnimacion);
        if (animacion == null) return false;

        this.animacionActual = animacion;
        frameActual = animacion.primerFrame;

        reproduciendo = true;
        textura = animaciones.getFrames()[animacion.primerFrame];

        if (observador != null)
            observador.onReproducir();
        return true;
    }

    public boolean reproducir(String nombreAnimacion, boolean bucle) {
        boolean ok = reproducir(nombreAnimacion);
        if (!ok) return false;
        this.bucle = bucle;
        return true;
    }

    public Textura getTextura() {
        return textura;
    }

    public void pausar() {
        reproduciendo = false;
        if (observador != null)
            observador.onPausar();
    }

    public boolean getReproduciendo() {
        return reproduciendo;
    }

    public boolean getBucle() {
        return bucle;
    }

    public void setBucle(boolean bucle) {
        this.bucle = bucle;
    }

    public void actualizar(float dt) {
        if (!reproduciendo) return;
        if (animacionActual == null) return;

        if (contadorTiempo > 0) {
            if (contadorTiempo > animaciones.getTiempoFrame()) {
                contadorTiempo = animaciones.getTiempoFrame();
            }
            contadorTiempo -= dt;
        }
        else {
            contadorTiempo = animaciones.getTiempoFrame();
            frameActual++;

            if (frameActual >= animacionActual.ultimoFrame) {
                if (bucle) {
                    frameActual = animacionActual.primerFrame;
                } else {
                    reproduciendo = false;
                    if (observador != null)
                        observador.onTerminar();

                    if (animacionActual.descanzo) {
                        textura = animaciones.getFrames()[animacionActual.primerFrame];
                    }
                    return;
                }
            }

            textura = animaciones.getFrames()[frameActual];
        }
    }
}