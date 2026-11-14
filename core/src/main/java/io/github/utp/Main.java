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
import io.github.utp.recursos.Sprites;

public class Main extends Game {
    private Juego juego;

    @Override
    public void create() {
        Sprites.cargar();
        Audio.cargar();
        
        juego = new Juego(this);
        setScreen(new SeleccionMenu(juego));
    }

    @Override
    public void resize(int width, int height) {
        juego.getCamara().actualizarResolucion(width, height);
    }

    @Override
    public void render() { 
        Escena escena = null;
        if (screen != null) escena = (Escena)screen;

        float dt = Gdx.graphics.getDeltaTime();
        juego.actualizar(dt);
        if (escena != null) escena.update(dt);

        ScreenUtils.clear(Color.BLACK);
        SpriteBatch batch = juego.getSpriteBatch();
        juego.getCamara().aplicar(batch);

        batch.begin();
        if (escena != null) escena.dibujar(batch);
        batch.end();
    }

    @Override
    public void dispose() {
        juego.terminar();
    }
}