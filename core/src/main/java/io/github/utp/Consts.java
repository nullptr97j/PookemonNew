package io.github.utp;

import com.badlogic.gdx.graphics.Color;

import io.github.utp.recursos.Fuente.Estilo;

public class Consts {
    public static int ANCHO = 240;
    public static int ALTO = 160;

    public static int TILE_TAMANO = 8;
    public static boolean DEBUG_MODE = false;

    public static final Estilo HP_ESTILO = new Estilo(
        new Color(0x424142ff),
        new Color(0xded2b5ff),
        0
    );

    public static final Estilo MACHO_ESTILO = new Estilo(
        new Color(0x42caffff),
        new Color(0xded2b5ff),
        0
    );

    public static final Estilo HEMBRA_ESTILO = new Estilo(
        new Color(0xff9a94ff),
        new Color(0xded2b5ff),
        0
    );

    public static final Estilo ELEMENTO_TEXTO_ESTILO = new Estilo(
        new Color(0x4a494aff),
        new Color(0xd6d2ceff),
        0
    );
}