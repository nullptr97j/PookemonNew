package io.github.utp.entidad;

import io.github.utp.juego.Animaciones;
import io.github.utp.juego.Animando;

public class SpriteAnimado extends Entidad {
    private Animando animando;

    public SpriteAnimado(EntidadBuilder builder, Animaciones animaciones) {
        super(builder, null);
        this.animando = new Animando(
            animaciones,
            null
        );
    }

    public boolean reproducir(String nombreAnimacion) {
        boolean resultado = animando.reproducir(nombreAnimacion);
        textura = animando.getTextura();
        return resultado;
    }

    public boolean reproducir(String nombreAnimacion, boolean bucle) {
        boolean resultado = animando.reproducir(nombreAnimacion, bucle);
        textura = animando.getTextura();
        return resultado;
    }

    public void pausar() {
        animando.pausar();
    }

    public boolean getBucle() {
        return animando.getBucle();
    }

    public void setBucle(boolean bucle) {
        animando.setBucle(bucle);
    }

    @Override 
    public void actualizar(float dt) {
        animando.actualizar(dt);
        textura = animando.getTextura();
    }
}