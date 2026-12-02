package io.github.utp.batalla;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.math.Vector2;

import io.github.utp.Consts;
import io.github.utp.entidad.Entidad;
import io.github.utp.entidad.EntidadBuilder;
import io.github.utp.entidad.Jugador.Genero;
import io.github.utp.juego.JugadorSkin;
import io.github.utp.juego.pokemon.Pokemon;
import io.github.utp.recursos.Fuente;
import io.github.utp.recursos.Fuente.Estilo;
import io.github.utp.sistemas.Textura;

public class HpCaja extends Entidad {
    private int nombreX, nombreY;
    private int barraHpX, barraHpY;
    protected Fuente fuente;
    protected Pokemon pokemon;
    private Estilo estiloGenero;
    private String generoIcono;

    static class BarraColores {
        public Color superior;
        public Color inferior;

        public BarraColores(Color superior, Color inferior) {
            this.superior = superior;
            this.inferior = inferior;
        }
    }

    private static final BarraColores[] COLORES_HP_BARRA = {
        new BarraColores(new Color(0xad414a), new Color(0xff593a)),
        new BarraColores(new Color(0xceaa08ff), new Color(0xffe33aff)),
        new BarraColores(new Color(0x5ad284ff), new Color(0x73fbadff))
    };

    public HpCaja(
        Textura sprite,
        Fuente fuenteMini,
        JugadorSkin skin,
        int x, int y,
        int nombreX, int nombreY,
        int barraHpX, int barraHpY
    ) {
        super(
            new EntidadBuilder()
                .conPosicion(x, y),
            sprite
        );

        this.nombreX = nombreX;
        this.nombreY = nombreY;
        this.fuente = fuenteMini;

        this.barraHpX = barraHpX;
        this.barraHpY = barraHpY;

        this.pokemon = skin.getPokemonElegido();

        this.estiloGenero = skin.getGenero() == Genero.Mujer ? Consts.HEMBRA_ESTILO : Consts.MACHO_ESTILO;
        this.generoIcono = skin.getGenero() == Genero.Mujer ? Fuente.HEMBRA_SYMBOLO : Fuente.MACHO_SYMBOLO;
    }

    public void dibujarBarra(
        SpriteBatch batch,
        BarraColores colores
    ) {
        int x = (int)this.x + barraHpX; int y = (int)this.y + barraHpY;

        Textura.dibujarRect(
            batch,
            x, y,
            48, 1,
            colores.superior
        );
        y++;
        Textura.dibujarRect(
            batch,
            x, y,
            48, 1,
            colores.inferior
        );
    }

    @Override
    public void dibujar(SpriteBatch batch) {
        super.dibujar(batch);

        Vector2 pos = fuente.dibujarTexto(
            batch,
            pokemon.getNombre(),
            (int)(x + nombreX),
            (int)(y + nombreY),
            Consts.HP_ESTILO
        );
        fuente.dibujarTexto(
            batch,
            generoIcono,
            (int)pos.x,
            (int)pos.y,
            estiloGenero
        );

        fuente.dibujarTexto(
            batch,
            "" + pokemon.getNivel(),
            (int)(x + nombreX + 75),
            (int)(y + nombreY + 1),
            Consts.HP_ESTILO
        );

        dibujarBarra(batch, COLORES_HP_BARRA[2]);
    }
}
