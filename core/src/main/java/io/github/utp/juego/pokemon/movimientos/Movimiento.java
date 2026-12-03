package io.github.utp.juego.pokemon.movimientos;

import io.github.utp.batalla.ContextoBatalla;
import io.github.utp.juego.pokemon.Tipo;
import io.github.utp.sistemas.cinematica.Cinematica;

public interface Movimiento {
    String getNombre();
    Tipo getTipo();
    int getPrecision();
    int getPp();
    int getPpMaximo();
    void gastarPp();
    boolean tienePp();

    void reiniciar();

    /* Ejecuta el movimiento: agrega los pasos cinemáticos necesarios */
    void ejecutar(ContextoBatalla ctx, Cinematica cinematica, boolean esJugador);
}