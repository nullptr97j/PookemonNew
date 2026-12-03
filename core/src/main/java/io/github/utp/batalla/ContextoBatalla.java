package io.github.utp.batalla;

import io.github.utp.entidad.PokemonSprite;
import io.github.utp.juego.pokemon.Pokemon;
import io.github.utp.juego.pokemon.movimientos.Movimiento;
import io.github.utp.sistemas.GestorEscenas;
import io.github.utp.sistemas.cinematica.Cinematica;
import io.github.utp.sistemas.cinematica.DialogoPaso;
import io.github.utp.ui.CajaDialogo;

public class ContextoBatalla {
    public final Pokemon pokemonJugador;
    public final Pokemon pokemonOponente;
    public final PokemonSprite spriteJugador;
    public final PokemonSprite spriteOponente;
    public final HpCajaJugador hpJugador;
    public final HpCaja hpOponente;
    public final CajaDialogo cajaDialogo;
    public final MenuBatalla menuBatalla;
    public final Cinematica cinematica;
    public final DialogoPaso pasoDialogo;
    public final GestorEscenas gestorEscenas;

    private Movimiento movimientoJugador;
    private Movimiento movimientoOponente;

    public ContextoBatalla(
        Pokemon pokemonJugador, Pokemon pokemonOponente,
        PokemonSprite spriteJugador, PokemonSprite spriteOponente,
        HpCajaJugador hpJugador, HpCaja hpOponente,
        CajaDialogo cajaDialogo, MenuBatalla menuBatalla,
        Cinematica cinematica, DialogoPaso pasoDialogo,
        GestorEscenas gestorEscenas
    ) {
        this.pokemonJugador = pokemonJugador;
        this.pokemonOponente = pokemonOponente;
        this.spriteJugador = spriteJugador;
        this.spriteOponente = spriteOponente;
        this.hpJugador = hpJugador;
        this.hpOponente = hpOponente;
        this.cajaDialogo = cajaDialogo;
        this.menuBatalla = menuBatalla;
        this.cinematica = cinematica;
        this.pasoDialogo = pasoDialogo;
        this.gestorEscenas = gestorEscenas;
    }

    public PokemonSprite getAtacante(boolean esJugador) {
        return esJugador ? spriteJugador : spriteOponente;
    }

    public PokemonSprite getDefensor(boolean esJugador) {
        return esJugador ? spriteOponente : spriteJugador;
    }

    public void setMovimientoJugador(Movimiento m) { this.movimientoJugador = m; }
    public Movimiento getMovimientoJugador() { return movimientoJugador; }
    public void setMovimientoOponente(Movimiento m) { this.movimientoOponente = m; }
    public Movimiento getMovimientoOponente() { return movimientoOponente; }
}