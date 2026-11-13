package io.github.utp.entidad;

import io.github.utp.juego.Animaciones;
import io.github.utp.juego.Animaciones.Animacion;

public class SpriteAnimado extends Entidad {
    private Animacion animacionActual = null;
    private int frameActual = 0;

    private Animaciones animaciones;

    private float contadorTiempo = 1.0f;
    private boolean reproduciendo = false;
    private boolean bucle = false;

    public SpriteAnimado(EntidadBuilder builder, Animaciones animaciones) {
        super(builder, null);
        this.animaciones = animaciones;
    }

    public boolean reproducir(String nombreAnimacion) {
        Animacion animacion = animaciones.getAnimacion(nombreAnimacion);
        if (animacion == null) return false;

        this.animacionActual = animacion;
        frameActual = animacion.primerFrame;

        reproduciendo = true;
        textura = animaciones.getFrames()[animacion.primerFrame];
        return true;
    }

    public boolean reproducir(String nombreAnimacion, boolean bucle) {
        boolean ok = reproducir(nombreAnimacion);
        if (!ok) return false;
        this.bucle = bucle;
        return true;
    }

    public void pausar() {
        reproduciendo = false;
    }

    public boolean getBucle() {
        return bucle;
    }

    public void setBucle(boolean bucle) {
        this.bucle = bucle;
    }

    @Override 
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

            if (bucle) {
                if (frameActual >= animacionActual.ultimoFrame) {
                    frameActual = animacionActual.primerFrame;
                }
            }
            else {
                reproduciendo = false;

                if (animacionActual.descanzo) {
                    textura = animaciones.getFrames()[animacionActual.primerFrame];
                }
                return;
            }

            textura = animaciones.getFrames()[frameActual];
        }
    }
}