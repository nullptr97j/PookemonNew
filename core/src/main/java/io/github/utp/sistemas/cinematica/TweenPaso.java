package io.github.utp.sistemas.cinematica;

import java.util.function.Consumer;

import com.badlogic.gdx.math.Interpolation;
import com.badlogic.gdx.math.MathUtils;

public class TweenPaso implements CinemaPaso {
    private final float duracion;
    private final Interpolation interpolacion;
    private final Consumer<Float> consumidor;
    private final float desde, hasta;
    private float pasado;

    public TweenPaso(
        float desde, float hasta,
        float duracion,
        Interpolation interpolation,
        Consumer<Float> consumidor
    ) {
        this.desde = desde; this.hasta = hasta;
        this.duracion = duracion;
        this.interpolacion = interpolation;
        this.consumidor = consumidor;
    }

    public void comenzar() {
        pasado = 0.0f;
        consumidor.accept(desde);
    }

    public void actualizar(float delta) {
        pasado += delta;
        float t = Math.min(1f, pasado / duracion);
        consumidor.accept(MathUtils.lerp(desde, hasta, interpolacion.apply(t)));
    }
    public boolean terminado() { return pasado >= duracion; }
}