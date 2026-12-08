package io.github.utp.batalla;

import io.github.utp.juego.pokemon.Pokemon;
import io.github.utp.juego.pokemon.movimientos.Movimiento;
import io.github.utp.sistemas.cinematica.AccionPaso;
import io.github.utp.sistemas.cinematica.Cinematica;
import io.github.utp.sistemas.cinematica.EsperaPaso;

public class EjecutorMovimiento {
    public static void ejecutar(
            ContextoBatalla ctx,
            Cinematica cinematica,
            Movimiento movimiento,
            boolean esJugador) {

        // int precision = movimiento.getPrecision();
        // int random = (int) (Math.random() * 100) + 1;
        // boolean movimientoFallo = precision > random;

        Pokemon atacante = ctx.getAtacante(esJugador).getPokemon();
        cinematica.add(new AccionPaso(() -> movimiento.gastarPp()));

        cinematica.add(new AccionPaso(() -> {
            ctx.pasoDialogo.marcarComenzado();
            ctx.cajaDialogo.onMensajes(new String[] {
                    atacante.getNombre() + " usó " + movimiento.getNombre() + "!"
            });
        }));
        cinematica.add(ctx.pasoDialogo);

        // if (!movimientoFallo) {
            movimiento.ejecutar(ctx, cinematica, esJugador);
            cinematica.add(ctx.pasoDialogo);
        // } else {
        //     ctx.pasoDialogo.marcarComenzado();
        //     cinematica.add(new AccionPaso(() -> {
        //         ctx.cajaDialogo.onMensajes(new String[]{
        //             "¡" +movimiento.getNombre() + " falló!"
        //         });
        //     }));
        //     cinematica.add(ctx.pasoDialogo);
        // }
    }
}