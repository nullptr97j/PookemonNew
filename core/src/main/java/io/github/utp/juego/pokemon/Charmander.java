// Charmander.java
package io.github.utp.juego.pokemon;

import java.util.List;
import io.github.utp.juego.pokemon.movimientos.MovimientoDaño;
import io.github.utp.juego.pokemon.movimientos.MovimientoEstado;
import io.github.utp.juego.pokemon.movimientos.MovimientoEstado.CambioStat;
import io.github.utp.juego.pokemon.movimientos.MovimientoEstado.Stat;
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
            .conTipo(Tipo.FUEGO)
            .conNombre("Charmander")
            .conHp(39)
            .conNivel(15)
            .conAtaque(52)
            .conDefensa(43)
            .conAtaqueEspecial(60)
            .conDefensaEspecial(50)
            .conVelocidad(65)
            .conMovimientos(
                new MovimientoDaño("Arañazo", Tipo.NORMAL, 40, 100, 35),
                new MovimientoEstado("Gruñido", Tipo.NORMAL, 100, 40, List.of(new CambioStat(false, Stat.ATAQUE, -1))),
                new MovimientoDaño("Ascuas", Tipo.FUEGO, 40, 100, 25)
                    .marcarAtaqueEspecial(true),
                new MovimientoEstado("PantallaHumo", Tipo.NORMAL, 100, 20, List.of(new CambioStat(false, Stat.VELOCIDAD, -1)))
            )
        );
    }
}