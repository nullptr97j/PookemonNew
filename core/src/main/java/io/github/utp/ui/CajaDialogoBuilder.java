package io.github.utp.ui;

import com.badlogic.gdx.graphics.Color;

import io.github.utp.juego.Entrada;
import io.github.utp.recursos.Fuente;
import io.github.utp.recursos.Recursos;
import io.github.utp.recursos.Sprites;
import io.github.utp.sistemas.Textura;

public class CajaDialogoBuilder {
    private Textura sprite;
    private Textura flechaSprite;
    private Fuente fuente;
    private Color textoColor, bordeColor;
    private int marginX = 1, marginY = 3;
    private boolean persistente = false;

    public CajaDialogoBuilder() {
        this.sprite = Sprites.CAJA_DIALOGO;
        this.flechaSprite = Sprites.FLECHA;
        this.fuente = Recursos.getInstancia().getFuente();
        this.textoColor = new Color(0x636163ff);
        this.bordeColor = new Color(0xd6d2ceff);
    }

    public CajaDialogoBuilder conSprite(Textura sprite) {
        this.sprite = sprite;
        return this;
    }

    public CajaDialogoBuilder conFlechaSprite(Textura flechaSprite) {
        this.flechaSprite = flechaSprite;
        return this;
    }

    public CajaDialogoBuilder conFuente(Fuente fuente) {
        this.fuente = fuente;
        return this;
    }

    public CajaDialogoBuilder conTextoColor(Color color) {
        this.textoColor = color;
        return this;
    }

    public CajaDialogoBuilder conBordeColor(Color color) {
        this.bordeColor = color;
        return this;
    }

    public CajaDialogoBuilder conMarginX(int marginX) {
        this.marginX = marginX;
        return this;
    }

    public CajaDialogoBuilder conMarginY(int marginY) {
        this.marginY = marginY;
        return this;
    }

    public CajaDialogoBuilder conPersistente(boolean persistente) {
        this.persistente = persistente;
        return this;
    }

    public CajaDialogo construir(Entrada entrada) {
        return new CajaDialogo(this, entrada);
    }

    public Textura getSprite() {
        return sprite;
    }

    public Textura getFlechaSprite() {
        return flechaSprite;
    }

    public Fuente getFuente() {
        return fuente;
    }

    public Color getTextoColor() {
        return textoColor;
    }

    public Color getBordeColor() {
        return bordeColor;
    }

    public int getMarginX() {
        return marginX;
    }

    public int getMarginY() {
        return marginY;
    }

    public boolean getPersistente() {
        return persistente;
    }
}
