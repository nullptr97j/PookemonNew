package io.github.utp.recursos;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.audio.Sound;

import io.github.utp.sistemas.Configuracion;

public class Sonido {
    private Sound sonido;

    public Sonido(String ruta) {
        sonido = Gdx.audio.newSound(Gdx.files.internal(ruta));
    }

    public void reproducir() {
        long id = sonido.play();
        sonido.setVolume(id, Configuracion.getInstancia().getVolumen());
    }
}
