package io.github.utp.ui;

import java.util.ArrayList;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import io.github.utp.sistemas.Direccion;

public abstract class Menu {
    protected ArrayList<Elemento> elementos = new ArrayList<>();
    protected int seleccion = 0;
    protected int x, y;
    protected int ancho, alto;
    protected Runnable onCerrar;
    protected int id;

    public static final int NO_ID = -1;

    public void actualizar(float dt) {
        for (Elemento elemento : elementos) {
            elemento.actualizar(dt);
        }
    }

    public boolean estaOcupado() {
        for (Elemento elemento : elementos) {
            if (elemento.estaOcupado()) return true;
        }
        return false;
    }

    public abstract void dibujar(SpriteBatch batch);
    public abstract boolean mover(Direccion direccion);

    public boolean confirmar() {
        Elemento elemento = elementos.get(seleccion);
        if (elemento != null) {
            boolean confirmar = elemento.confirmar();
            if (confirmar) {
                elemento.getObservadores().forEach((observador) -> observador.onConfirmar(elemento));
            }
            return confirmar;
        }
        return false;
    }

    public void agregarElemento(Elemento elemento) {
        elementos.add(elemento);
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getId() {
        return id;
    }
}