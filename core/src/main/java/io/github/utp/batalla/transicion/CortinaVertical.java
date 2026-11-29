package io.github.utp.batalla.transicion;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import io.github.utp.Consts;
import io.github.utp.sistemas.Textura;

public class CortinaVertical {
    private static final float MITAD = Consts.ALTO / 2.0f; // 80
    private float apertura = 0.0f;

    public void setApertura(float apertura) {
        this.apertura = Math.max(0.0f, Math.min(MITAD, apertura));
    }

    public float getApertura() { return apertura; }
    public boolean estaAbierta() { return apertura >= MITAD; }
    public void cerrar() { apertura = 0.0f; }

    public void dibujar(SpriteBatch batch) {
        if (estaAbierta()) return;

        int desplazamiento = (int) apertura;
        int alto = (int) MITAD;

        Textura.dibujarRect(batch, 0, -desplazamiento, Consts.ANCHO, alto, Color.BLACK);
        Textura.dibujarRect(batch, 0, (int) MITAD + desplazamiento, Consts.ANCHO, alto, Color.BLACK);
    }
}