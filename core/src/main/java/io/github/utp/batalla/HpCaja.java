package io.github.utp.batalla;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.math.Interpolation;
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
import io.github.utp.sistemas.cinematica.Cinematica;
import io.github.utp.sistemas.cinematica.MoverPaso;
import io.github.utp.sistemas.cinematica.TweenPaso;

public class HpCaja extends Entidad {
    private int nombreX, nombreY;
    private int barraHpX, barraHpY;
    protected Fuente fuente;
    protected Pokemon pokemon;
    protected float velocidad = 150.0f;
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

    protected float hpAnimado;
    private Cinematica cinematicaHp;
    private Vector2 posicionBase;

    private static final BarraColores[] COLORES_HP_BARRA = {
        // Rojo
        new BarraColores(new Color(0xad414aff), new Color(0xff593aff)),
         // Amarillo
        new BarraColores(new Color(0xceaa08ff), new Color(0xffe33aff)),
          // Verde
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
            new EntidadBuilder(),
            sprite
        );
        this.posicionBase = new Vector2(x, y);

        this.nombreX = nombreX;
        this.nombreY = nombreY;
        this.fuente = fuenteMini;

        this.barraHpX = barraHpX;
        this.barraHpY = barraHpY;
        this.y = y;

        this.pokemon = skin.getPokemonElegido();

        this.estiloGenero = skin.getGenero() == Genero.Mujer ? Consts.HEMBRA_ESTILO : Consts.MACHO_ESTILO;
        this.generoIcono = skin.getGenero() == Genero.Mujer ? Fuente.HEMBRA_SYMBOLO : Fuente.MACHO_SYMBOLO;

        this.hpAnimado = pokemon.getHpMaximo();
        this.cinematicaHp = new Cinematica();
        ocultar();
    }

    public void ocultar() {}

    public MoverPaso mostrar() {
        return new MoverPaso(
            x, posicionBase.x,
            velocidad,
            (x) -> this.x = x
        );
    }

    public void dibujarBarra(
        SpriteBatch batch,
        BarraColores colores,
        float porcentaje
    ) {
        int anchoBarra = (int)(48 * porcentaje);
        int x = (int)this.x + barraHpX;
        int y = (int)this.y + barraHpY;
        Textura.dibujarRect(batch, x, y, anchoBarra, 1, colores.superior);
        y++;
        Textura.dibujarRect(batch, x, y, anchoBarra, 1, colores.inferior);
    }

    public float getHpAnimado() {
        return Math.round(hpAnimado);
    }

    private BarraColores obtenerColorBarra() {
        float porcentaje = getHpAnimado() / pokemon.getHpMaximo();
        if (porcentaje > 0.5f) return COLORES_HP_BARRA[2];      // Verde
        if (porcentaje > 0.2f) return COLORES_HP_BARRA[1];      // Amarillo
        return COLORES_HP_BARRA[0];                              // Rojo
    }

    public void animarHp(int nuevoHp) {
        cinematicaHp.resetear();
        cinematicaHp.add(new TweenPaso(
            hpAnimado, nuevoHp,
            1.0f,
            Interpolation.linear,
            (hp) -> this.hpAnimado = hp
        ));
        cinematicaHp.comenzar();
    }

    public void actualizar(float dt) {
        if (cinematicaHp != null) {
            cinematicaHp.actualizar(dt);
        }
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

        dibujarBarra(
            batch,
            obtenerColorBarra(),
            getHpAnimado() / pokemon.getHpMaximo()
        );
    }
}
