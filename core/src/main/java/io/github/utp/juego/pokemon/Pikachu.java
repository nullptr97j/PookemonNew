package io.github.utp.juego.pokemon;

import io.github.utp.recursos.Audio;
import io.github.utp.recursos.Sprites;

public class Pikachu extends Pokemon {
    public Pikachu() {
        super(
            new PokemonBuilder(
                Sprites.PIKACHU_FRAMES,
                Sprites.PIKACHU_DETRAS,
                Audio.PIKACHU_SFX
            )
            .conNombre("Pikachu")
            .conHp(23)
            .conNivel(8)
            .conAtaque(13)
            .conDefensa(11)
            .conAtaqueEspecial(13)
            .conDefensaEspecial(13)
            .conVelocidad(19)
        );
    }
}