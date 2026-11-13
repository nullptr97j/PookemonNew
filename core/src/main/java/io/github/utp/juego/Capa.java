package io.github.utp.juego;

import io.github.utp.Consts;

public class Capa {
    private int ancho, alto;
    private int[] tiles;

    public Capa(int tiles[], int ancho, int alto) {
        this.tiles = tiles;
        this.ancho = ancho;
        this.alto = alto;
    }

    public boolean esSolido(int x, int y) {
        if (x >= 0 && x < ancho && y >= 0 && y < alto) {
            return tiles[y * ancho + x] != 0;
        }
        return true;
    }

    public int getAncho() {
        return ancho;
    }

    public int getAlto() {
        return alto;
    }

    public int getAnchoPx() {
        return ancho * Consts.TILE_TAMANO;
    }

    public int getAltoPx() {
        return alto * Consts.TILE_TAMANO;
    }
}
