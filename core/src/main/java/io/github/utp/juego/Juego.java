package io.github.utp.juego;

import com.badlogic.gdx.graphics.g2d.SpriteBatch;

import io.github.utp.Main;
import io.github.utp.entidad.Jugador;
import io.github.utp.recursos.Fuente;
import io.github.utp.recursos.Sprites;
import io.github.utp.sistemas.Camara;
import io.github.utp.sistemas.cinematica.Cinematica;
import io.github.utp.ui.Ui;

public class Juego {
    private SpriteBatch batch;
    private Camara camera = new Camara();
    private Entrada entrada = new Entrada();
    private Cinematica cinematica = new Cinematica();
    private Ui ui = new Ui();
    private Fuente fuente;

    private Escena nuevaEscena;
    private Main main;
    private JugadorSkin skinElejido;

    private JugadorSkin skins[] = new JugadorSkin[] {
        new JugadorSkin(
            Jugador.Genero.Hombre,
            Sprites.JUGADOR_HOMBRE_SPRITE,
            Sprites.JUGADOR_HOMBRE_FRAMES
        ),
        new JugadorSkin(
            Jugador.Genero.Mujer,
            Sprites.JUGADOR_MUJER_SPRITE,
            Sprites.JUGADOR_MUJER_FRAMES
        )
    };

    public Juego(Main main) {
        this.main = main;

        batch = new SpriteBatch();
        fuente = new Fuente(
            Sprites.FUENTE,
            "ABCDEFGHIJKLMNOPQRSTUVWXYZ" + 
            "abcdefghijklmnopqrstuvwxyz" +
            ">:ÁÉÍÓÚÜÑáéíóúüñ./()¡!¿?=;<>+-" +
            "0123456789 "
        );
    }

    public void elejirJugador(Jugador.Genero genero) {
        skinElejido = getSkin(genero);
    }
    
    public JugadorSkin getSkin(Jugador.Genero genero) {
        return skins[genero.ordinal()];
    }

    public JugadorSkin getSkinElejido() {
        return skinElejido;
    }

    public JugadorSkin getSkinOponente() {
        return getSkin(skinElejido.getGenero().opuesto());
    }

    public void actualizar(float dt) {
        if (nuevaEscena != null) {
            ui.limpiarMenus();
            main.setScreen(nuevaEscena);

            nuevaEscena = null;
        }

        ui.actualizar(entrada);
        cinematica.actualizar(dt);
    }

    public void cambiarEscena(Escena escena) {
        nuevaEscena = escena;
    }

    public Fuente getFuente() {
        return fuente;
    }

    public Camara getCamara() {
        return camera;
    }

    public Cinematica getCinematica() {
        return cinematica;
    }

    public SpriteBatch getSpriteBatch() {
        return batch;
    }

    public Ui getUi() {
        return ui;
    }

    public Entrada getEntrada() {
        return entrada;
    }

    public void terminar() {
        batch.dispose();
    }
}
