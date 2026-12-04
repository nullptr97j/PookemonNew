package io.github.utp.batalla;

import io.github.utp.juego.JugadorSkin;
import io.github.utp.recursos.Fuente;
import io.github.utp.recursos.Sprites;

public class HpCajaOponente extends HpCaja {
    public HpCajaOponente(
        JugadorSkin oponenteSkin,
        Fuente fuenteMini
    ) {
        super(
            Sprites.OPONENTE_HP,
            fuenteMini,
            oponenteSkin,
            13, 17,
            6, 3,
            39, 17
        );
    }

    public void ocultar() {
        x = -textura.getAncho();
    }
}