package io.github.utp.entidad;

import com.badlogic.gdx.math.Vector2;

import io.github.utp.juego.JugadorSkin;
import io.github.utp.recursos.Sprites;
import io.github.utp.sistemas.Textura;
import io.github.utp.sistemas.cinematica.MoverPaso;

public class Entrenador extends Entidad {
    protected JugadorSkin skin;
    private Vector2 posicionInicial;
    private Vector2 posicionBase;
    private Vector2 offset;
    private Vector2 posicionPasto;

    public static final float VELOCIDAD = 120.0f;

    public Entrenador(
        Entidad pasto,
        float pastoX, float pastoY,
        JugadorSkin skin
    ) {
        super(
            new EntidadBuilder(),
            null
        );

        this.skin = skin;
        textura = getSpriteBase();
        resolverPosicion(pastoX, pastoY);

        this.x = pasto.x + offset.x;
        this.y = pasto.y + offset.y;
    }

    public Textura getSpriteBase() {
        return skin.getSprite();
    }

    public void resolverPosicion(
        float pastoX, float pastoY
    ) {
        int anchoJugador = textura.getAncho();
        int altoJugador = textura.getAlto();       

        int anchoPasto = Sprites.PASTO.getAncho();
        int altoPasto = Sprites.PASTO.getAlto();

        float offsetX = (anchoPasto - anchoJugador) / 2.0f;
        float offsetY = altoPasto / 2.0f - altoJugador;

        this.offset = new Vector2(offsetX, offsetY);
        this.posicionBase = new Vector2(
            pastoX + offsetX,
            pastoY + offsetY
        );
        this.posicionPasto = new Vector2(pastoX, pastoY);
    }

    public Vector2 getOffset() {
        return offset;
    }

    public Vector2 getPosicionInicial() {
        return posicionInicial;
    }

    public Vector2 getPosicionBase() {
        return posicionBase;
    }

    public Vector2 getPosicionPasto() {
        return posicionPasto;
    }

    public MoverPaso moverX(float destinoX) {
        return new MoverPaso(
            x, destinoX,
            VELOCIDAD,
            x -> this.x = x
        );
    }
}
