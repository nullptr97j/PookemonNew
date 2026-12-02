package io.github.utp.batalla;

import com.badlogic.gdx.graphics.g2d.SpriteBatch;

import io.github.utp.Consts;
import io.github.utp.juego.JugadorSkin;
import io.github.utp.recursos.Fuente;
import io.github.utp.recursos.Sprites;

public class HpCajaJugador extends HpCaja {
    public HpCajaJugador(
        JugadorSkin jugadorSkin,
        Fuente fuenteMini
    ) {
        super(
            Sprites.JUGADOR_HP,
            fuenteMini,
            jugadorSkin,
            126,  75,
            14, 3,
            47, 17
        );
    }

    public void dibujar(SpriteBatch batch) {
        super.dibujar(batch);

        fuente.dibujarTexto(
            batch,
            pokemon.getHpActual() + "/ " + pokemon.getHpMaximo(),
            (int)(x + 64),
            (int)(y + 21),
            Consts.HP_ESTILO
        );
    }
}