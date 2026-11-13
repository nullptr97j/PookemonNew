package io.github.utp.juego;

import java.util.HashMap;

import io.github.utp.sistemas.Textura;

public class Animaciones {
    public class Animacion {
        public int primerFrame, ultimoFrame;
        public boolean descanzo;

        public Animacion(int primerFrame, int ultimoFrame) {
            this.primerFrame = primerFrame;
            this.ultimoFrame = ultimoFrame;
        }

        public Animacion conDescanzo(boolean descanzo) {
            this.descanzo = descanzo;
            return this;
        }
    }

    private float tiempoFrame = 1.0f;
    private Textura[] frames;
    private HashMap<String, Animacion> animaciones = new HashMap<>();

    public Animaciones(Textura[] frames) {
        this.frames = frames;
    }

    public int getCantidadFrames() {
        return frames.length;
    } 

    public void setTiempoFrame(int frames) {
        tiempoFrame = frames * (1.0f / 60.0f);
    }

    public Animacion agregarAnimacion(String nombre, int primerFrame, int cantidadFrames) {
        Animacion animacion = new Animacion(primerFrame, primerFrame+cantidadFrames);
        animaciones.put(nombre, animacion);
        return animacion;
    }

    public Animacion getAnimacion(String nombre) {
        return animaciones.get(nombre);
    }

    public float getTiempoFrame() {
        return tiempoFrame;
    }

    public void setTiempoFrame(float tiempoFrame) {
        this.tiempoFrame = tiempoFrame;
    }

    public Textura[] getFrames() {
        return frames;
    }
}