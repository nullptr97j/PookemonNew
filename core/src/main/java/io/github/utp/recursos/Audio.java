package io.github.utp.recursos;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.audio.Sound;

public class Audio {
    public static Sound NOTIFICACION_SFX;
    public static Sound CLICK_SFX;

    private static Sound cargarSonido(String path) {
        return Gdx.audio.newSound(Gdx.files.internal(path));
    }

    public static void cargar() {
        NOTIFICACION_SFX = cargarSonido("notificacion.wav");
        CLICK_SFX = cargarSonido("click.wav");
    }
}
