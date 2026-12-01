package io.github.utp.ui.elementos;

import com.badlogic.gdx.graphics.g2d.SpriteBatch;

import io.github.utp.escenas.Estadio;
import io.github.utp.juego.Animando;
import io.github.utp.juego.ObservadorAnimando;
import io.github.utp.juego.pokemon.Pokemon;
import io.github.utp.sistemas.GestorEscenas;
import io.github.utp.sistemas.Textura;
import io.github.utp.sistemas.transiciones.TransicionFade;

public class CajaPokemon extends Caja {
    private Pokemon pokemon;
    private Animando animando;
    private boolean reproduciendo = false; 

    class CambiarEscena implements ObservadorAnimando {
        private GestorEscenas gestorEscenas;

        public CambiarEscena(GestorEscenas gestorEscenas) {
            this.gestorEscenas = gestorEscenas;
        }

        @Override 
        public void onTerminar() {
            gestorEscenas.cambiarConTransicion(Estadio.FABRICA, new TransicionFade());
        }
    }

    public CajaPokemon(
        Pokemon pokemon,
        GestorEscenas gestorEscenas
    ) {
        this.pokemon = pokemon;
        animando = new Animando(
            pokemon.getAnimacionesFrente(),
            new CambiarEscena(gestorEscenas)
        );
        animando.reproducir(Pokemon.ANIM_INTRO);
        animando.pausar();
    }

    public Pokemon getPokemon() {
        return pokemon;
    }

    @Override
    public boolean confirmar() {
        if (reproduciendo) return false;
        reproduciendo = true;
        animando.reproducir(Pokemon.ANIM_INTRO);
        pokemon.getGrito().reproducir();
        return true;
    }
    @Override
    public boolean estaOcupado() {
        return reproduciendo;
    }

    @Override
    public void actualizar(float dt) {
        animando.actualizar(dt);
    }

    @Override
    public void dibujar(SpriteBatch batch) {
        super.dibujar(batch);

        Textura sprite = animando.getTextura();

        int centroX = x + (ancho - sprite.getAncho()) / 2;
        int centroY = y + (alto - sprite.getAlto()) / 2;

        sprite.dibujar(
            batch,
            centroX,
            centroY
        );
    }
}