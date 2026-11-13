package io.github.utp.ui;

import com.badlogic.gdx.graphics.g2d.SpriteBatch;

import io.github.utp.sistemas.Direccion;

public class MenuHorizontal extends Menu {

    public MenuHorizontal(int x, int y, int ancho, int alto) {
        this.x = x;
        this.y = y;
        this.ancho = ancho;
        this.alto = alto;
    }

    public void dibujar(SpriteBatch batch) {
        if (elementos.isEmpty()) return;

        int elementoAncho = this.ancho / elementos.size();
        int elementoX = x;

        for (int i = 0; i < elementos.size(); i++) {
            Elemento elemento = elementos.get(i);
            elemento.setSeleccionado(i == seleccion);
            elemento.setRect(
                elementoX, y,
                elementoAncho,
                alto
            );
            elemento.dibujar(batch);
            elementoX += elementoAncho;
        }
    }

    public void mover(Direccion direccion) {
        switch (direccion) {
            case DERECHA:
                seleccion++;
                seleccion %= elementos.size();
            break;

            case IZQUIERDA:
                seleccion--;

                if (seleccion < 0) {
                    seleccion = elementos.size()-1;
                }
            break;
        
            default:
                break;
        }
    }

    public void negar() {

    }
}
