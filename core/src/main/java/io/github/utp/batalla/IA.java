package io.github.utp.batalla;

import com.badlogic.gdx.math.MathUtils;

import io.github.utp.juego.pokemon.Pokemon;
import io.github.utp.juego.pokemon.movimientos.Movimiento;

public class IA {
    public static Movimiento elegirMovimiento(Pokemon oponente) {
        Movimiento[] movimientos = oponente.getMovimientos();
        return movimientos[MathUtils.random(movimientos.length-1)];
    }
}