package io.github.utp.ui.elementos;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;

import io.github.utp.recursos.Sprites;
import io.github.utp.sistemas.Textura;
import io.github.utp.ui.Elemento;

public class Caja extends Elemento {
    private Textura tiles[] = Sprites.CAJA_FRAMES;

    @Override 
    public void dibujar(SpriteBatch batch) {
        if (!seleccionado) {
            batch.setColor(new Color(0x7371adFF));
        }

        Textura.dibujarCaja(batch, tiles, x, y, ancho, alto);

        batch.setColor(Color.WHITE);
    }
}
