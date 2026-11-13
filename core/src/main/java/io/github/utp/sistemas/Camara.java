package io.github.utp.sistemas;

import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.utils.viewport.FitViewport;
import com.badlogic.gdx.utils.viewport.Viewport;

import io.github.utp.Consts;

public class Camara {
    private OrthographicCamera camara;
    private Viewport viewport;

    public Camara() {
        camara = new OrthographicCamera();
        camara.setToOrtho(true, Consts.ANCHO, Consts.ALTO);

        viewport = new FitViewport(Consts.ANCHO, Consts.ALTO, camara);
    }

    public void actualizar() {
        camara.update();
        viewport.apply();
    }

    public void aplicar(SpriteBatch batch) {
        batch.setProjectionMatrix(viewport.getCamera().combined);
    }

    public void actualizarResolucion(int ancho, int alto) {
        viewport.update(ancho, alto, true);
    }
}