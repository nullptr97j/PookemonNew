package io.github.utp.juego;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input.Keys;

public class Entrada {
    public enum Boton {
        Up, Down,
        Left, Right,
        Start, Select,
        A, B
    }

    private int[] teclas = new int[] {
        Keys.UP, Keys.DOWN,
        Keys.LEFT, Keys.RIGHT,
        Keys.ENTER, Keys.DEL,
        Keys.Z, Keys.X
    };

    public Entrada() {}

    public boolean botonPresionado(Boton boton) {
        return Gdx.input.isKeyJustPressed(teclas[boton.ordinal()]);
    }

    public boolean botonSostenido(Boton boton) {
        return Gdx.input.isKeyPressed(teclas[boton.ordinal()]);
    }
}