package io.github.utp.juego.pokemon;

import io.github.utp.recursos.Audio;
import io.github.utp.recursos.Sprites;

public class Charmander extends Pokemon {
    public Charmander() {
        super(
            new PokemonBuilder(
                Sprites.CHARMANDER_FRAMES,
                Sprites.CHARMANDER_DETRAS,
                Audio.CHARMANDER_SFX
            )
            .conNombre("Charmander")
            .conHp(33)
            .conNivel(13)
            .conAtaque(18)
            .conDefensa(16)
            .conAtaqueEspecial(20)
            .conDefensaEspecial(18)
            .conVelocidad(21)
        );
    }
}