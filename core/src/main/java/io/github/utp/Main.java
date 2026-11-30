package io.github.utp;

import com.badlogic.gdx.Game;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.utils.ScreenUtils;

import io.github.utp.escenas.SeleccionMenu;
import io.github.utp.juego.Escena;
import io.github.utp.juego.Juego;
import io.github.utp.recursos.Audio;
import io.github.utp.recursos.Recursos;
import io.github.utp.recursos.Sprites;
import io.github.utp.sistemas.GestorEscenas;

public class Main extends Game {
    private Juego juego;
    private GestorEscenas gestorEscenas;

    @Override
    public void create() {
        Sprites.cargar();
        Audio.cargar();

        Audio.BULBASAUR_SFX.reproducir();

        Recursos recursos = new Recursos();
        recursos.cargar();
        Recursos.setInstancia(recursos);
        
        juego = new Juego(this);
        gestorEscenas = new GestorEscenas(this, juego); 
        gestorEscenas.cambiarA(SeleccionMenu.FABRICA);
    }

    @Override
    public void resize(int width, int height) {
        juego.getCamara().actualizarResolucion(width, height);
    }

    @Override
    public void render() {
        Escena escena = null;
        if (screen != null)
            escena = (Escena) screen;
        float dt = Gdx.graphics.getDeltaTime();

        juego.actualizar(dt);
        gestorEscenas.actualizar(dt);

        if (escena != null)
            escena.update(dt);

        ScreenUtils.clear(Color.BLACK);
        SpriteBatch batch = juego.getBatch();
        juego.getCamara().aplicar(batch);

        batch.begin();
        if (escena != null)
            escena.dibujar(batch);
        gestorEscenas.dibujar(batch);
        batch.end();
    }

    @Override
    public void dispose() {
    }
}