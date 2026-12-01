package io.github.utp.juego;
import io.github.utp.juego.pokemon.Pokemon;
import io.github.utp.juego.registros.Registro;

public class Registros {
    private Registro<Pokemon> registroPokemon = new Registro<>();

    public Registro<Pokemon> getRegistroPokemon() {
        return registroPokemon;
    }
}