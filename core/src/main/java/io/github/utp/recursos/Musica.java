package io.github.utp.recursos;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.audio.Music;

import io.github.utp.sistemas.Configuracion;

public class Musica {
    private Music musica;

    public Musica(String ruta) {
        musica = Gdx.audio.newMusic(Gdx.files.internal(ruta));
    }

    public void reproducir() {
        reproducir(false);
    }

    public void reproducir(boolean bucle) {
        if (bucle) {
            musica.setLooping(true);
        }
        
        musica.setVolume(Configuracion.singleton.getVolumen());
        musica.play();
    }

    public boolean reproduciendose() {
        return musica.isPlaying();
    }

    public boolean getBucle() {
        return musica.isLooping();
    }
}
