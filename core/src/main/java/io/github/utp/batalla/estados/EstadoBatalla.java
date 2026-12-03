package io.github.utp.batalla.estados;

import com.badlogic.gdx.graphics.g2d.SpriteBatch;

public interface EstadoBatalla {
    void entrar();
    void salir();
    void actualizar(float dt);
    void dibujar(SpriteBatch batch);
}