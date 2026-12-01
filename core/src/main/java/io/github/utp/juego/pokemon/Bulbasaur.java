package io.github.utp.juego.pokemon;

import io.github.utp.recursos.Audio;
import io.github.utp.recursos.Sprites;

public class Bulbasaur extends Pokemon {
    public Bulbasaur() {
        super(
            new PokemonBuilder(
                Sprites.BULBASAUR_FRAMES,
                Sprites.BULBASAUR_DETRAS,
                Audio.BULBASAUR_SFX
            )
            .conNombre("Bulbasaur")
            .conHp(29)
            .conNivel(10)
            .conAtaque(14)
            .conDefensa(14)
            .conAtaqueEspecial(18)
            .conDefensaEspecial(18)
            .conVelocidad(14)
        );
    }
}