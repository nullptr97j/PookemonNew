package io.github.utp.juego;

import com.badlogic.gdx.graphics.g2d.SpriteBatch;

import io.github.utp.Main;
import io.github.utp.sistemas.Camara;
import io.github.utp.sistemas.cinematica.Cinematica;
import io.github.utp.ui.Ui;

public class Juego {
    private SpriteBatch batch;
    private Camara camara;
    private Entrada entrada;
    private Cinematica cinematica;
    private Ui ui;

    public Juego(Main main) {
        batch = new SpriteBatch();
        camara = new Camara();
        entrada = new Entrada();
        cinematica = new Cinematica();
        ui = new Ui();
    }

    public void actualizar(float dt) {
        ui.actualizar(entrada);
        cinematica.actualizar(dt);
    }

    public SpriteBatch getBatch() {
        return batch;
    }

    public Camara getCamara() {
        return camara;
    }

    public Entrada getEntrada() {
        return entrada;
    }

    public Cinematica getCinematica() {
        return cinematica;
    }

    public Ui getUi() {
        return ui;
    }
}