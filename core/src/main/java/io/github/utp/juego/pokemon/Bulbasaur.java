package io.github.utp.juego.pokemon;

import java.util.List;
import io.github.utp.juego.pokemon.movimientos.MovimientoDaño;
import io.github.utp.juego.pokemon.movimientos.MovimientoEstado;
import io.github.utp.juego.pokemon.movimientos.MovimientoEstado.CambioStat;
import io.github.utp.juego.pokemon.movimientos.MovimientoEstado.Stat;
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
            .conTipo(Tipo.PLANTA)
            .conHp(29).conNivel(10)
            .conAtaque(14).conDefensa(14)
            .conAtaqueEspecial(18).conDefensaEspecial(18)
            .conVelocidad(14)
            .conMovimientos(
                new MovimientoDaño("Placaje", Tipo.NORMAL, 40, 100, 35),
                new MovimientoEstado("Gruñido", Tipo.NORMAL, 100, 40, List.of(
                    new CambioStat(false, Stat.ATAQUE, -1)
                )),
                new MovimientoEstado("Drenadoras", Tipo.PLANTA, 90, 10, List.of()),
                new MovimientoDaño("LátigoCepa", Tipo.PLANTA, 45, 100, 25)
            )
        );
    }
}