package io.github.utp.ui.elementos;

import com.badlogic.gdx.graphics.g2d.SpriteBatch;

import io.github.utp.entidad.Jugador;
import io.github.utp.escenas.Estadio;
import io.github.utp.juego.JugadorSkin;
import io.github.utp.recursos.Recursos;
import io.github.utp.sistemas.GestorEscenas;
import io.github.utp.sistemas.Textura;
import io.github.utp.sistemas.transiciones.TransicionFade;

public class CajaSkin extends Caja {
    private JugadorSkin skin;
    private GestorEscenas gestorEscenas;

    public CajaSkin(
        Jugador.Genero genero,
        GestorEscenas gestorEscenas
    ) {
        this.skin = Recursos.getInstancia().getSkin(genero);
        this.gestorEscenas = gestorEscenas;
    }

    @Override
    public boolean confirmar() {
        Recursos.getInstancia().elegirJugador(skin.getGenero());
        gestorEscenas.cambiarConTransicion(Estadio.FABRICA, new TransicionFade());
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
