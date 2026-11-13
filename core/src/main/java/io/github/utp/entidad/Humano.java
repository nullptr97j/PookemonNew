package io.github.utp.entidad;

import io.github.utp.juego.Animaciones;
import io.github.utp.juego.JugadorSkin;
import io.github.utp.sistemas.Direccion;

public class Humano extends SpriteAnimado {
    // --- Constantes de configuración ---
    public static final float VELOCIDAD = 40.0f;
    public static final float POSICION_INICIAL_X = 10.0f;
    public static final float POSICION_INICIAL_Y = 87.0f;

    public Humano(EntidadBuilder builder, Animaciones animaciones) {
        super(builder, animaciones);
    }

    /** Actualiza la animación y orientación según la dirección elegida. */
    public void aplicarDireccion(Direccion dir, boolean caminando) {
        switch (dir) {
            case IZQUIERDA -> {
                reproducir(JugadorSkin.ANIM_COSTADO, true);
                voltearX = false;
            }
            case DERECHA -> {
                reproducir(JugadorSkin.ANIM_COSTADO, true);
                voltearX = true;
            }
            case ARRIBA -> {
                reproducir(JugadorSkin.ANIM_DETRAS, true);
                voltearX = false;
            }
            case ABAJO -> {
                reproducir(JugadorSkin.ANIM_FRENTE, true);
                voltearX = false;
            }
            case NINGUNA -> {
                setBucle(false);
            }
        }

        if (!caminando) {
            setBucle(false);
            pausar();
        }
    }
}
