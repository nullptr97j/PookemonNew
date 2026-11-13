package io.github.utp.entidad;

import com.badlogic.gdx.graphics.g2d.SpriteBatch;

import io.github.utp.Consts;
import io.github.utp.juego.Juego;
import io.github.utp.juego.JugadorSkin;
import io.github.utp.recursos.Audio;
import io.github.utp.sistemas.Direccion;

public class Oponente extends Humano {
    private JugadorSkin skinOponente;

    public Oponente(
        Juego juego
    ) {
        super(
            new EntidadBuilder()
                .conPosicion(Consts.ANCHO - Jugador.POSICION_INICIAL_X - 15.0f, Jugador.POSICION_INICIAL_Y),
            juego.getSkinOponente().getAnimaciones()
        );
        skinOponente = juego.getSkinOponente();
        aplicarDireccion(Direccion.DERECHA, false);

        Audio.NOTIFICACION_SFX.play();
    }

    @Override
    public void dibujar(SpriteBatch batch) {
        super.dibujar(batch);
    }
}
