package io.github.utp.ui;

import java.util.ArrayList;

import com.badlogic.gdx.graphics.g2d.SpriteBatch;

import io.github.utp.sistemas.Direccion;

public abstract class Menu {
    protected ArrayList<Elemento> elementos = new ArrayList<>();

    protected int seleccion = 0;

    protected int x, y;
    protected int ancho, alto;

    public abstract void dibujar(SpriteBatch batch);
    public abstract void mover(Direccion direccion);

    public boolean confirmar() {
        return elementos.get(seleccion).confirmar();
    }
    public abstract void negar();

    public void agregarElemento(Elemento elemento) {
        elementos.add(elemento);
    }
}
