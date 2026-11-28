package io.github.utp.recursos;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.audio.Music;

import io.github.utp.sistemas.Configuracion;

public class Musica {
    private Music musica;
    private static Musica musicaReproduciendose;

    public Musica(String ruta) {
        musica = Gdx.audio.newMusic(Gdx.files.internal(ruta));
    }

    public void reproducir() {
        reproducir(false);
    }

    public void reproducir(boolean bucle) {
        if (musicaReproduciendose != null) {
            musicaReproduciendose.stop();
            musicaReproduciendose = null;
        }

        if (bucle) {
            musica.setLooping(true);
        }
        
        Musica.musicaReproduciendose = this;
        musica.setVolume(Configuracion.singleton.getVolumen());
        musica.play();
    }

    public void stop() {
        musica.stop();
    }

    public boolean reproduciendose() {
        return musica.isPlaying();
    }

    public boolean getBucle() {
        return musica.isLooping();
    }
}
