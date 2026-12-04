package io.github.utp.recursos;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.audio.Music;
import com.badlogic.gdx.files.FileHandle;
import io.github.utp.sistemas.Configuracion;

public class Musica {
    private Music musicaIntro;
    private Music musicaLoop;
    private boolean tieneIntro;
    
    private static Musica musicaReproduciendose;

    public Musica(String ruta) {
        String nombreBase = ruta;
        String rutaIntro = nombreBase + "_intro.ogg";

        FileHandle archivoIntro = Gdx.files.internal(rutaIntro);
        if (archivoIntro.exists()) {
            musicaIntro = Gdx.audio.newMusic(archivoIntro);
            tieneIntro = true;
        } else {
            tieneIntro = false;
        }

        musicaLoop = Gdx.audio.newMusic(Gdx.files.internal(ruta + ".ogg"));
    }

    public void reproducir() {
        reproducir(false);
    }

    public void reproducir(boolean bucle) {
        // Detener la música anterior si hay una reproduciéndose y no es esta misma
        if (musicaReproduciendose != null && musicaReproduciendose != this) {
            musicaReproduciendose.stop();
        }

        float volumen = Configuracion.getInstancia().getVolumen();

        if (tieneIntro) {
            // Configurar volumenes
            musicaIntro.setVolume(volumen);
            musicaLoop.setVolume(volumen);
            
            // El loop se aplica al archivo principal, no a la intro
            musicaLoop.setLooping(bucle);
            
            // LA MAGIA: Cuando la intro termine, reproducir el loop
            musicaIntro.setOnCompletionListener(m -> {
                musicaLoop.play();
            });
            
            musicaIntro.play();
        } else {
            // Comportamiento normal si no hay intro
            musicaLoop.setVolume(volumen);
            musicaLoop.setLooping(bucle);
            musicaLoop.play();
        }
        
        Musica.musicaReproduciendose = this;
    }

    public void stop() {
        if (tieneIntro && musicaIntro != null) {
            musicaIntro.stop();
        }
        if (musicaLoop != null) {
            musicaLoop.stop();
        }
    }

    public boolean reproduciendose() {
        if (tieneIntro && musicaIntro != null && musicaIntro.isPlaying()) {
            return true;
        }
        return musicaLoop != null && musicaLoop.isPlaying();
    }

    public boolean getBucle() {
        return musicaLoop != null && musicaLoop.isLooping();
    }
}