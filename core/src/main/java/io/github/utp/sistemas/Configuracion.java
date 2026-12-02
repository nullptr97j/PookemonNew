package io.github.utp.sistemas;

public class Configuracion {
    private float volumen = 0.5f;

    public final static Configuracion singleton = new Configuracion();

    public void setVolumen(float volumen) {
        this.volumen = volumen;
    }

    public float getVolumen() {
        return volumen;
    }
}
