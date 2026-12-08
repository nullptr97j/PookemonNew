package io.github.utp.juego;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input.Keys;
import com.badlogic.gdx.controllers.Controller;
import com.badlogic.gdx.controllers.ControllerMapping;
import com.badlogic.gdx.controllers.Controllers;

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

    // Rastrea el estado de los botones del control en el frame anterior
    // para emular el comportamiento de "isKeyJustPressed"
    private boolean[] botonesControllerAnterior = new boolean[Boton.values().length];

    public Entrada() {
    }

    // Obtiene el primer controlador conectado de forma segura
    private Controller getController() {
        if (Controllers.getControllers().size > 0) {
            return Controllers.getControllers().first();
        }
        return null;
    }

    // Evalua si un boton especifico del controlador esta activo (D-pad o Stick)
    private boolean isControllerButtonActive(Controller c, Boton boton) {
        ControllerMapping map = c.getMapping();
        switch (boton) {
            case Up:
                return c.getAxis(map.axisLeftY) < -0.5f ||
                        c.getButton(map.buttonDpadUp);
            case Down:
                return c.getAxis(map.axisLeftY) > 0.5f ||
                        c.getButton(map.buttonDpadDown);
            case Left:
                return c.getAxis(map.axisLeftX) < -0.5f ||
                        c.getButton(map.buttonDpadLeft);
            case Right:
                return c.getAxis(map.axisLeftX) > 0.5f ||
                        c.getButton(map.buttonDpadRight);
            case Start:
                return c.getButton(map.buttonStart);
            case Select:
                return c.getButton(map.buttonBack);
            case A:
                return c.getButton(map.buttonA);
            case B:
                return c.getButton(map.buttonB);
            default:
                return false;
        }
    }

    boolean mandoBotonPresionado(Boton boton) {
        int index = boton.ordinal();
        // Verificar Controlador
        Controller c = getController();
        if (c != null) {
            boolean estadoActual = isControllerButtonActive(c, boton);
            // Solo retorna true si esta presionado AHORA, pero NO lo estaba en el frame
            // anterior
            boolean fuePresionado = estadoActual && !botonesControllerAnterior[index];

            // Actualizamos el estado para el próximo frame
            botonesControllerAnterior[index] = estadoActual;

            return fuePresionado;
        }

        // Si no hay controlador, nos aseguramos de que el estado se limpie
        botonesControllerAnterior[index] = false;
        return false;
    }

    public boolean botonPresionado(Boton boton) {
        int index = boton.ordinal();
        boolean botonMandoPresionado = mandoBotonPresionado(boton);

        // Prioridad al Teclado
        if (Gdx.input.isKeyJustPressed(teclas[index])) {
            return true;
        }
        return botonMandoPresionado;
    }

    public boolean botonSostenido(Boton boton) {
        // Prioridad al Teclado
        if (Gdx.input.isKeyPressed(teclas[boton.ordinal()])) {
            return true;
        }

        // Verificar Controlador
        Controller c = getController();
        if (c != null) {
            return isControllerButtonActive(c, boton);
        }

        return false;
    }
}