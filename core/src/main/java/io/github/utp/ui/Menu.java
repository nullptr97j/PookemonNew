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
        Elemento elemento = elementos.get(seleccion);
        if (elemento != null) {
            boolean confirmar = elemento.confirmar();
            if (elemento.onConfirmar != null && confirmar) {
                elemento.onConfirmar.run();
            }
            return confirmar;
        }
        return false;
    }
    public abstract void negar();

    public void agregarElemento(Elemento elemento) {
        elementos.add(elemento);
    }
}
