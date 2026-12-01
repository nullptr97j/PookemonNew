package io.github.utp.juego;

import io.github.utp.entidad.Jugador;
import io.github.utp.juego.pokemon.Pokemon;
import io.github.utp.recursos.Fuente;
import io.github.utp.sistemas.Textura;

public class JugadorSkin {
    private Jugador.Genero genero;
    private Animaciones animaciones;
    private Animaciones animacionesBatalla;
    private Textura sprite;
    private String nombre;
    private Pokemon pokemonElegido = null;

    public static final String ANIM_FRENTE  = "frente";
    public static final String ANIM_DETRAS  = "detras";
    public static final String ANIM_COSTADO = "costado";
    public static final String ANIM_BATALLA = "batalla";

    public JugadorSkin(
        String nombre,
        Jugador.Genero genero,
        Textura sprite,
        Textura[] frames,
        Textura[] framesBatalla
    ) {
        this.nombre = nombre;
        this.sprite = sprite;
        this.genero = genero;

        animaciones = new Animaciones(frames);
        animaciones.agregarAnimacion(ANIM_FRENTE,  0, 4).conDescanzo(true);
        animaciones.agregarAnimacion(ANIM_DETRAS,  4, 4).conDescanzo(true);
        animaciones.agregarAnimacion(ANIM_COSTADO, 8, 4).conDescanzo(true);
        animaciones.setTiempoFrame(8);

        animacionesBatalla = new Animaciones(framesBatalla);
        animacionesBatalla.agregarAnimacion(ANIM_BATALLA,  0, 4)
            .conDescanzo(true);
        animacionesBatalla.setTiempoFrame(12);
    }

    public String getTitulo() {
        return genero.getTitulo().toUpperCase() + " "
            + Fuente.PKM_SYMBOLO + " "
            + nombre.toUpperCase();
    }

    public String getNombre() {
        return nombre;
    }

    public Jugador.Genero getGenero() {
        return genero;
    }

    public Textura getSprite() {
        return sprite;
    }

    public Animaciones getAnimaciones() {
        return animaciones;
    }

    public Animaciones getAnimacionesBatalla() {
        return animacionesBatalla;
    }

    public Pokemon getPokemonElegido() {
        return pokemonElegido;
    }

    public void setPokemonElegido(Pokemon pokemonElegido) {
        this.pokemonElegido = pokemonElegido;
    }
}