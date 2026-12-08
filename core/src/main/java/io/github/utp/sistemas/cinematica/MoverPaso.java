package io.github.utp.sistemas.cinematica;

import java.util.function.Consumer;

public class MoverPaso implements CinemaPaso {
    private float comienzo, meta, velocidad, actual = 0.0f;
    private boolean terminado = false;
    private Consumer<Float> consumidor;

    public MoverPaso(
        float comienzo,
        float meta,
        float velocidad,
        Consumer<Float> consumidor
    ) {
        this.comienzo = comienzo;
        this.meta = meta;
        this.velocidad = velocidad;
        this.consumidor = consumidor;
    }

    public void comenzar() {
        actual = comienzo;
        terminado = false;
    }
    
    public void actualizar(float dt) {
        float delta = dt * velocidad;
        if (actual < meta) {
            actual = Math.min(actual + delta, meta);
        } else if (actual > meta) {
            actual = Math.max(actual - delta, meta);
        }
        else {
            actual = meta;
            terminado = true;
        }
        consumidor.accept(actual);
    }

    public boolean terminado() {
        return terminado;
    }
}
