package io.github.utp.ui.elementos;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import io.github.utp.recursos.Fuente;
import io.github.utp.recursos.Sprites;
import io.github.utp.ui.Elemento;

public class ElementoTexto extends Elemento {
    private String texto;
    private Fuente fuente;

    public ElementoTexto(String texto, Fuente fuente) {
        this.texto = texto;
        this.fuente = fuente;
    }

    @Override
    public boolean confirmar() {
        return true;
    }

    @Override
    public void dibujar(SpriteBatch batch) {
        if (seleccionado) {
            Sprites.FLECHA_SELECCION.dibujar(
                batch,
                x + 7,
                y + 10
            );
        }

        fuente.dibujarTexto(
            batch, texto,
            x + 15, y + 8,
            new Color(0x4a494aff),
            new Color(0xd6d2ceff),
            0
        );
    }
}