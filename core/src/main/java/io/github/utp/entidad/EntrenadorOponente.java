package io.github.utp.entidad;

import io.github.utp.juego.JugadorSkin;

public class EntrenadorOponente extends Entrenador {
    public EntrenadorOponente(
        Entidad pasto,
        float pastoX, float pastoY,
        JugadorSkin skin
    ) {
        super(pasto, pastoX, pastoY, skin);
        textura = skin.getSprite();
    }
}
