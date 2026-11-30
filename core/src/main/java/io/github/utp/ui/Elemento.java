package io.github.utp.ui;

import com.badlogic.gdx.graphics.g2d.SpriteBatch;

public abstract class Elemento {
    protected int ancho = 0, alto = 0;
    protected int x = 0, y = 0;
    protected boolean seleccionado;
    public Runnable onConfirmar;

    public void setRect(int x, int y, int ancho, int alto) {
        this.x = x;
        this.y = y;
        this.ancho = ancho;
        this.alto = alto;
    }

    public void setSeleccionado(boolean seleccionado) {
        this.seleccionado = seleccionado;
    }

    public boolean getSeleccionado() {
        return seleccionado;
    }

    public abstract void dibujar(SpriteBatch batch);
    public boolean confirmar() {
        return false;
    }
}
