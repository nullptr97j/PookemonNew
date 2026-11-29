package io.github.utp.batalla.transicion;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import io.github.utp.Consts;
import io.github.utp.entidad.Entidad;
import io.github.utp.entidad.EntidadBuilder;
import io.github.utp.sistemas.Textura;

public class ParticulasViento extends Entidad {
    private static final int NIVELES_OPACIDAD = 16;

    private final float velocidad;
    private float desplazamiento = 0.0f;
    private float opacidad = 0.5f;

    private final Color colorAnterior = new Color();

    public ParticulasViento(EntidadBuilder builder, Textura textura, float velocidad) {
        super(builder, textura);
        this.velocidad = velocidad;
    }

    public void setOpacidad(float opacidad) {
        float limitada = Math.max(0.0f, Math.min(1.0f, opacidad));
        int nivel = Math.round(limitada * NIVELES_OPACIDAD);
        this.opacidad = nivel / (float) NIVELES_OPACIDAD;
    }

    public float getOpacidad() { return opacidad; }
    public boolean estaVisible() { return opacidad > 0.0f; }

    @Override
    public void actualizar(float dt) {
        if (!estaVisible() || textura == null) return;

        int ancho = textura.getAncho();
        if (ancho <= 0) return;

        // Scroll continuo derecha
        desplazamiento = (desplazamiento + velocidad * dt) % ancho;
    }

    @Override
    public void dibujar(SpriteBatch batch) {
        if (!estaVisible() || textura == null) return;

        int ancho = textura.getAncho();
        if (ancho <= 0) return;

        colorAnterior.set(batch.getColor());
        batch.setColor(1.0f, 1.0f, 1.0f, opacidad);

        // Repetimos el sprite las veces que hagan falta para cubrir la pantalla
        float inicio = x - desplazamiento;
        for (float tileX = inicio; tileX < Consts.ANCHO; tileX += ancho) {
            textura.dibujar(batch, (int) tileX, (int) y);
        }

        batch.setColor(colorAnterior);
    }
}