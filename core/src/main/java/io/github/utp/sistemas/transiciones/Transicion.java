package io.github.utp.sistemas.transiciones;

import com.badlogic.gdx.graphics.g2d.SpriteBatch;

public interface Transicion {
    void comenzar();
    void actualizar(float dt);
    void dibujar(SpriteBatch batch);
    boolean terminada();
    boolean puntoMedioAlcanzado();
    void terminar();
}