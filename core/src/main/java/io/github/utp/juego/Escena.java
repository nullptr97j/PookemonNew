package io.github.utp.juego;

import java.util.ArrayList;
import java.util.List;

import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;

import io.github.utp.Consts;
import io.github.utp.entidad.Entidad;
import io.github.utp.entidad.EntidadBuilder;
import io.github.utp.sistemas.Textura;

public class Escena implements Screen {
    protected Entidad fondo;
    protected List<Entidad> entidades = new ArrayList<>();

    @Override
    public void show() {
        entidades.clear();
        mostrar();
    }

    public void mostrar() {
    }

    public void setFondo(Textura fondo) {
        this.fondo = new EntidadBuilder()
            .conPosicion(
                (Consts.ANCHO-fondo.getAncho())/2,
                (Consts.ALTO-fondo.getAlto())/2
            )
            .construir(fondo);
    }

    @Override    
    public void render(float dt) {    }

    public void actualizar(float dt) {
        for (Entidad entidad : entidades) {
            entidad.actualizar(dt);
        }
    }

	public void dibujar(SpriteBatch batch) {
        if (fondo != null) fondo.dibujar(batch);
        for (Entidad entidad : entidades) {
            entidad.dibujar(batch);
        }
    }

    @Override
	public void resize(int width, int height) {

    }

    @Override
	public void pause() {

    }

    @Override
	public void resume() {

    }

    @Override
	public void hide() {

    }

    @Override
	public void dispose() {

    }
}
