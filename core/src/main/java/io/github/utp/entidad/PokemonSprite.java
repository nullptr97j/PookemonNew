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
        visible = false;
    }

    public Pokemon getPokemon() {
        return tipo;
    }

    public String getNombre() {
        return tipo.getNombre();
    }

    public void mostrar(float x, float y) {
        if (esOponente) {
            reproducir(Pokemon.ANIM_INTRO);
        }
        this.x = x - textura.getAncho() / 4;
        this.y = y + 4;
        tipo.getGrito().reproducir();
        visible = true;
    }

    @Override
    public void dibujar(SpriteBatch batch) {
        if (!esOponente) {
            textura = tipo.getSpriteDetras();
        }
        super.dibujar(batch);
    }
}