package io.github.utp.ui;

import java.util.ArrayList;
import java.util.List;

import com.badlogic.gdx.graphics.g2d.SpriteBatch;

import io.github.utp.sistemas.ObservadorElemento;

public abstract class Elemento {
    protected int ancho = 0, alto = 0;
    protected int x = 0, y = 0;
    protected boolean seleccionado;
    protected int id = -1;
    private List<ObservadorElemento> observadores = new ArrayList<>();

    public void setRect(int x, int y, int ancho, int alto) {
        this.x = x;
        this.y = y;
        this.ancho = ancho;
        this.alto = alto;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getId() {
        return id;
    }

    public void setSeleccionado(boolean seleccionado) {
        this.seleccionado = seleccionado;

        if (seleccionado) {
            onSeleccionado();
        }
    }

    public void onSeleccionado() {
        observadores.forEach((observador) -> observador.onSeleccionado(this));
    }

    public boolean getSeleccionado() {
        return seleccionado;
    }

    public Elemento agregarObservador(ObservadorElemento observador) {
        observadores.add(observador);
        return this;
    }

    public List<ObservadorElemento> getObservadores() {
        return observadores;
    }

    public void actualizar(float dt) {}
    public abstract void dibujar(SpriteBatch batch);
    public boolean confirmar() {
        return false;
    }

    public boolean estaOcupado() {
        return false;
    }
}
