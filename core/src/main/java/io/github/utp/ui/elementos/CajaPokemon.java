package io.github.utp.ui.elementos;

import com.badlogic.gdx.graphics.g2d.SpriteBatch;

import io.github.utp.juego.Pokemon;
import io.github.utp.sistemas.Textura;

public class CajaPokemon extends Caja {
    private Pokemon pokemon;

    public CajaPokemon(Pokemon pokemon) {
        this.pokemon = pokemon;
    }

    @Override
    public boolean confirmar() {
        return true;
    }

    @Override
    public void dibujar(SpriteBatch batch) {
        super.dibujar(batch);

        Textura sprite = pokemon.getAnimacionesFrente().getFrames()[0];

        int centroX = x + (ancho - sprite.getAncho()) / 2;
        int centroY = y + (alto - sprite.getAlto()) / 2;

        sprite.dibujar(
            batch,
            centroX,
            centroY
        );
    }
}