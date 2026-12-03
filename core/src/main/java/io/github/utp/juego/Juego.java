package io.github.utp.juego;

import com.badlogic.gdx.graphics.g2d.SpriteBatch;

import io.github.utp.Consts;
import io.github.utp.Main;
import io.github.utp.juego.Entrada.Boton;
import io.github.utp.juego.pokemon.Bulbasaur;
import io.github.utp.juego.pokemon.Charmander;
import io.github.utp.juego.pokemon.Pikachu;
import io.github.utp.juego.pokemon.Pokemon;
import io.github.utp.juego.registros.Registro;
import io.github.utp.sistemas.Camara;
import io.github.utp.sistemas.cinematica.Cinematica;
import io.github.utp.ui.Ui;

public class Juego {
    private SpriteBatch batch;
    private Camara camara;
    private Entrada entrada;
    private Cinematica cinematica;
    private Ui ui;
    private Registros registros;

    public Juego(Main main) {
        batch = new SpriteBatch();
        camara = new Camara();
        entrada = new Entrada();
        cinematica = new Cinematica();
        registros = new Registros();

        Registro<Pokemon> pkmRegistro = registros.getRegistroPokemon();
        pkmRegistro.agregarEntrada(new Bulbasaur());
        pkmRegistro.agregarEntrada(new Pikachu());
        pkmRegistro.agregarEntrada(new Charmander());

        ui = new Ui();
    }

    public void actualizar(float dt) {
        if (Consts.DEBUG_MODE && entrada.botonPresionado(Boton.Start)) {
            cinematica.forzarTerminar();
            return;
        }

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

    public Registros getRegistros() {
        return registros;
    }

    public Ui getUi() {
        return ui;
    }
}