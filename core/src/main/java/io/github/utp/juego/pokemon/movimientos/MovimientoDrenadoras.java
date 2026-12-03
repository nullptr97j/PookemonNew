package io.github.utp.juego.pokemon.movimientos;

import io.github.utp.batalla.ContextoBatalla;
import io.github.utp.juego.pokemon.Pokemon;
import io.github.utp.juego.pokemon.Tipo;
import io.github.utp.juego.pokemon.efectos.EfectoDrenadoras;
import io.github.utp.sistemas.cinematica.AccionPaso;
import io.github.utp.sistemas.cinematica.Cinematica;
import io.github.utp.sistemas.cinematica.EsperaPaso;

public class MovimientoDrenadoras implements Movimiento {
    private final String nombre;
    private final Tipo tipo;
    private final int precision;
    private final int ppMaximo;
    private int pp;
    
    public MovimientoDrenadoras(String nombre, Tipo tipo, int precision, int pp) {
        this.nombre = nombre;
        this.tipo = tipo;
        this.precision = precision;
        this.pp = pp;
        this.ppMaximo = pp;
    }
    
    @Override public String getNombre() { return nombre; }
    @Override public Tipo getTipo() { return tipo; }
    @Override public int getPrecision() { return precision; }
    @Override public int getPp() { return pp; }
    @Override public int getPpMaximo() { return ppMaximo; }
    @Override public void gastarPp() { if (pp > 0) pp--; }
    @Override public boolean tienePp() { return pp > 0; }

    @Override public void reiniciar() {
        pp = ppMaximo;
    }
    
    @Override
    public void ejecutar(ContextoBatalla ctx, Cinematica cinematica, boolean esJugador) {
        cinematica.add(new AccionPaso(() -> {
            Pokemon defensor = ctx.getDefensor(esJugador).getPokemon();
            if (defensor.tieneEfecto(EfectoDrenadoras.class)) {
                // Ya tiene Drenadoras, no hacer nada
                ctx.pasoDialogo.marcarComenzado();
                ctx.cajaDialogo.onMensajes(new String[] { "¡Pero no tuvo efecto!" });
            } else {
                defensor.agregarEfecto(new EfectoDrenadoras());
                ctx.pasoDialogo.marcarComenzado();
                ctx.cajaDialogo.onMensajes(new String[] { 
                    "¡" + defensor.getNombre() + " fue plantado con Drenadoras!" 
                });
            }
        }));
        cinematica.add(ctx.pasoDialogo);
        cinematica.add(new EsperaPaso(0.3f));
    }
}