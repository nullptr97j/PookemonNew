package io.github.utp.ui;

import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import io.github.utp.sistemas.Direccion;

public class MenuGrid extends Menu {
    private int cols;

    public MenuGrid(int x, int y, int ancho, int alto, int cols) {
        this.x = x;
        this.y = y;
        this.ancho = ancho;
        this.alto = alto;
        this.cols = cols;
    }

    @Override
    public void dibujar(SpriteBatch batch) {
        if (elementos.isEmpty()) return;

        int filas = (int) Math.ceil((double) elementos.size() / cols);
        int cellW = ancho / cols;
        int cellH = alto / filas;

        for (int i = 0; i < elementos.size(); i++) {
            Elemento el = elementos.get(i);
            int col = i % cols;
            int fila = i / cols;

            el.setSeleccionado(i == seleccion);
            el.setRect(x + col * cellW, y + fila * cellH, cellW, cellH);
            el.dibujar(batch);
        }
    }

    @Override
    public boolean mover(Direccion direccion) {
        if (elementos.isEmpty()) return false;

        int filas = (int) Math.ceil((double) elementos.size() / cols);
        int filaActual = seleccion / cols;
        int colActual = seleccion % cols;

        switch (direccion) {
            case DERECHA:
                if (colActual < cols - 1 && seleccion + 1 < elementos.size()) {
                    seleccion++;
                }
                break;
            case IZQUIERDA:
                if (colActual > 0) {
                    seleccion--;
                }
                break;
            case ABAJO:
                if (filaActual < filas - 1 && seleccion + cols < elementos.size()) {
                    seleccion += cols;
                }
                break;
            case ARRIBA:
                if (filaActual > 0) {
                    seleccion -= cols;
                }
                break;
            default:
                return false;
        }
        return true;
    }
}