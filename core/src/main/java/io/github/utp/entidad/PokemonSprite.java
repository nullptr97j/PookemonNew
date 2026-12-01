package io.github.utp.entidad;

import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import io.github.utp.juego.pokemon.Pokemon;

public class PokemonSprite extends SpriteAnimado {
    private Pokemon tipo;
    private boolean esOponente;

    public PokemonSprite(
        Pokemon tipo,
        boolean esOponente
    ) {
        super(
            new EntidadBuilder(),
            tipo.getAnimacionesFrente()
        );
        this.tipo = tipo;
        this.esOponente = esOponente;
    }

    public void mostrar(float x, float y) {
        if (esOponente) {
            reproducir(Pokemon.ANIM_INTRO);
        }
        else {
            textura = tipo.getSpriteDetras();
        }

        this.x = x - textura.getAncho() / 2;
        this.y = y - textura.getAlto() / 2;
        tipo.getGrito().reproducir();
    }

    @Override
    public void dibujar(SpriteBatch batch) {
        super.dibujar(batch);
    }
}