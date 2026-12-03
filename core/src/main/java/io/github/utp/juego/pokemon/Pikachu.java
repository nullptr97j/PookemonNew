// Pikachu.java
package io.github.utp.juego.pokemon;

import java.util.List;
import io.github.utp.juego.pokemon.movimientos.MovimientoDaño;
import io.github.utp.juego.pokemon.movimientos.MovimientoEstado;
import io.github.utp.juego.pokemon.movimientos.MovimientoEstado.CambioStat;
import io.github.utp.juego.pokemon.movimientos.MovimientoEstado.Stat;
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
            .conTipo(Tipo.ELECTRICO)
            .conHp(23).conNivel(8)
            .conAtaque(13).conDefensa(11)
            .conAtaqueEspecial(13).conDefensaEspecial(13)
            .conVelocidad(19)
            .conMovimientos(
                new MovimientoEstado("Gruñido", Tipo.NORMAL, 100, 40, List.of(
                    new CambioStat(false, Stat.ATAQUE, -1)
                )),
                new MovimientoDaño("Impactrueno", Tipo.ELECTRICO, 40, 100, 30),
                new MovimientoEstado("Látigo", Tipo.NORMAL, 100, 30, List.of(
                    new CambioStat(false, Stat.DEFENSA, -1)
                )),
                new MovimientoDaño("OndaTrueno", Tipo.ELECTRICO, 0, 90, 20)
            )
        );
    }
}