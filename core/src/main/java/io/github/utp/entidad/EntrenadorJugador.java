package io.github.utp.entidad;

import io.github.utp.juego.Animando;
import io.github.utp.juego.JugadorSkin;
import io.github.utp.sistemas.Textura;

public class EntrenadorJugador extends Entrenador {
    private Animando animando;

    public EntrenadorJugador(
        Entidad pasto,
        float pastoX, float pastoY,
        JugadorSkin skin
    ) {
        super(pasto, pastoX, pastoY, skin);

        animando = new Animando(
            skin.getAnimacionesBatalla(),
            null
        );
        animando.reproducir(JugadorSkin.ANIM_BATALLA);
        animando.pausar();
    }

    @Override
    public Textura getSpriteBase() {
        return skin.getAnimacionesBatalla().getFrames()[0];
    }

    public void reproducirAnimacion() {
        animando.reproducir(JugadorSkin.ANIM_BATALLA);
    }

    public void actualizar(float dt) {
        super.actualizar(dt);
        animando.actualizar(dt);
        textura = animando.getTextura();
    }
}
