package io.github.utp.ui.elementos;

import com.badlogic.gdx.graphics.g2d.SpriteBatch;

import io.github.utp.entidad.Jugador;
import io.github.utp.escenas.Estadio;
import io.github.utp.juego.Juego;
import io.github.utp.juego.JugadorSkin;
import io.github.utp.sistemas.Textura;

public class CajaSkin extends Caja {
    private JugadorSkin skin;
    private Juego juego;

    public CajaSkin(
        Juego juego,
        Jugador.Genero genero
    ) {
        this.juego = juego;
        this.skin = juego.getSkin(genero);
    }

    @Override
    public boolean confirmar() {
        juego.elejirJugador(skin.getGenero());
        juego.cambiarEscena(new Estadio(juego));
        return true;
    }

    @Override
    public void dibujar(SpriteBatch batch) {
        super.dibujar(batch);

        Textura sprite = skin.getSprite();

        int centroX = x + (ancho - sprite.getAncho()) / 2;
        int centroY = y + (alto - sprite.getAlto()) / 2;

        sprite.dibujar(
            batch,
            centroX,
            centroY
        );
    }
}
