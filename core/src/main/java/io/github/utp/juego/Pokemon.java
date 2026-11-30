package io.github.utp.juego;

import io.github.utp.recursos.Sonido;
import io.github.utp.sistemas.Textura;

public class Pokemon {
    private Animaciones animacionesFrente;
    private Textura spriteDetras;
    private Sonido grito;

    public Pokemon(
        Textura[] framesFrente,
        Textura spriteDetras,
        Sonido grito
    ) {
        this.animacionesFrente = new Animaciones(framesFrente);
        this.spriteDetras = spriteDetras;
        this.grito = grito;

        this.animacionesFrente.agregarAnimacion("introduccion", 0, framesFrente.length);
    }

    public Animaciones getAnimacionesFrente() {
        return animacionesFrente;
    }

    public Textura getSpriteDetras() {
        return spriteDetras;
    }

    public Sonido getGrito() {
        return grito;
    }
}