package io.github.utp.recursos;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import com.badlogic.gdx.math.MathUtils;

import io.github.utp.entidad.Jugador;
import io.github.utp.juego.JugadorSkin;
import io.github.utp.juego.pokemon.Pokemon;
import io.github.utp.juego.registros.Registro;

public class Recursos {
    private static Recursos instancia = null;
    private Fuente fuente, fuenteMini;
    private JugadorSkin[] skins;
    private JugadorSkin skinElegida;

    private Recursos() {
        fuente = new Fuente(
            Sprites.FUENTE,
            "ABCDEFGHIJKLMNOPQRSTUVWXYZ" + 
            "abcdefghijklmnopqrstuvwxyz" +
            ">:ÁÉÍÓÚÜÑáéíóúüñ./()¡!¿?=;<>+-" +
            "0123456789, "
        );

        fuenteMini = new Fuente(
            Sprites.FUENTE_PEQUENA,
            "0123456789!?.-*°/" +
            "ABCDEFGHIJKLMNOPQRSTUVWXYZ" +
            "abcdefghijklmnopqrstuvwxyz" +
            " " + Fuente.MACHO_SYMBOLO + Fuente.HEMBRA_SYMBOLO
            + Fuente.NIVEL_SYMBOLO + Fuente.PODER_SYMBOLO
        );
        
        skins = new JugadorSkin[] {
                new JugadorSkin(
                        "Brendan",
                        Jugador.Genero.Hombre,
                        Sprites.JUGADOR_HOMBRE_SPRITE,
                        Sprites.JUGADOR_HOMBRE_FRAMES,
                        Sprites.JUGADOR_HOMBRE_BATALLA_FRAMES
                    ),
                new JugadorSkin(
                        "May",
                        Jugador.Genero.Mujer,
                        Sprites.JUGADOR_MUJER_SPRITE,
                        Sprites.JUGADOR_MUJER_FRAMES,
                        Sprites.JUGADOR_MUJER_BATALLA_FRAMES
                    )
        };
    }

    public static void setInstancia(Recursos recursos) {
        Recursos.instancia = recursos;
    }

    public static Recursos getInstancia() {
        if (instancia == null) {
            instancia = new Recursos();
        }
        return instancia;
    }
    
    public Fuente getFuente() { return fuente; }
    public Fuente getFuenteMini() { return fuenteMini; }

    public JugadorSkin getSkin(Jugador.Genero genero) {
        return skins[genero.ordinal()];
    }

    public void elegirJugador(Jugador.Genero genero) {
        skinElegida = getSkin(genero);
    }

    public void elegirPokemon(
        Pokemon pokemon,
        Registro<Pokemon> registroPokemon
    ) {
        getSkinElegida().setPokemonElegido(pokemon);
        pokemon.iniciarBatalla();

        List<Pokemon> otrosPokemon = new ArrayList<>();
        Iterator<Pokemon> pokemones = registroPokemon.iterator();

        while (pokemones.hasNext()) {
            Pokemon pokemonActual = pokemones.next();
            if (pokemonActual != pokemon) {
                otrosPokemon.add(pokemonActual);
            }
        }
        
        Pokemon pokemonOponente = otrosPokemon.get(MathUtils.random(otrosPokemon.size()-1));
        pokemonOponente.iniciarBatalla();
        getSkinOponente().setPokemonElegido(pokemonOponente);
    }

    public JugadorSkin[] getSkins() {
        return skins;
    }

    public void setSkins(JugadorSkin[] skins) {
        this.skins = skins;
    }

    public JugadorSkin getSkinElegida() {
        return skinElegida;
    }

    public JugadorSkin getSkinOponente() {
        return skins[skinElegida.getGenero().opuesto().ordinal()];
    }

    public void setSkinElegida(JugadorSkin skinElegida) {
        this.skinElegida = skinElegida;
    }
}