package io.github.utp.sistemas.cinematica;

public class EsperaPaso implements CinemaPaso {
    private final float duracion;
    private float pasado;

    public EsperaPaso(float duracion) {
        this.duracion = duracion;
    }

    public void comenzar() {
        pasado = 0.0f;
    }

    public void actualizar(float delta) {
        pasado += delta;
    }
    public boolean terminado() {
        return pasado >= duracion;
    }
}