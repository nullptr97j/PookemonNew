package io.github.utp.ui;

import java.util.ArrayList;

import com.badlogic.gdx.graphics.g2d.SpriteBatch;

import io.github.utp.juego.Entrada;
import io.github.utp.juego.Entrada.Boton;
import io.github.utp.recursos.Audio;
import io.github.utp.sistemas.Direccion;

public class Ui {
    protected ArrayList<Menu> menus = new ArrayList<>();
    protected int menuSeleccionadoId = -1;
    protected boolean activado = true;

    public void limpiarMenus() {
        menus.clear();
        menuSeleccionadoId = -1;
    }

    public void agregarMenu(Menu menu) {
        menus.add(menu);

        if (menuSeleccionadoId == -1){
            menuSeleccionadoId = menus.size()-1;
        }
    }

    private void mandarDireccion(Direccion direccion) {
        for (Menu menu : menus) {
            if (menu.mover(direccion)) {
                Audio.CLICK_SFX.reproducir();
                break;
            }
        }
    }

    private void mandarIngreso(Boton boton) {
        switch (boton) {
            case Up:
                mandarDireccion(Direccion.ARRIBA);
            break;

            case Down:
                mandarDireccion(Direccion.ABAJO);
            break;

            case Left:
                mandarDireccion(Direccion.IZQUIERDA);
            break;

            case Right:
                mandarDireccion(Direccion.DERECHA);
            break;

            case A:
                if (menuSeleccionadoId != -1) {
                    if (menus.get(menuSeleccionadoId).confirmar()) {
                        Audio.CLICK_SFX.reproducir();
                    }
                }
            break;

            case B:
                if (menuSeleccionadoId != -1) {
                    menus.get(menuSeleccionadoId).negar();
                }
            break;

            default:
                break;
        }
    }

    public void activar() {
        this.activado = true;
    }

    public void desactivar() {
        this.activado = false;
    }

    public boolean isActivado() {
        return activado;
    }

    public void actualizar(float dt, Entrada entrada) {
        if (!activado) return;

        for (Boton boton: Boton.values()) {
            if (entrada.botonPresionado(boton)) {
                mandarIngreso(boton);
            }
        }

        for (Menu menu : menus) {
            menu.actualizar(dt);
        }
    }

    public void dibujar(SpriteBatch batch) {
        for (Menu menu : menus) {
            menu.dibujar(batch);
        }
    }
}
