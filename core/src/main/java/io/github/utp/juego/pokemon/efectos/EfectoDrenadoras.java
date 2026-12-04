package io.github.utp.juego.pokemon.efectos;

import io.github.utp.batalla.ContextoBatalla;
import io.github.utp.juego.pokemon.Pokemon;

public class EfectoDrenadoras implements Efecto {
    @Override
    public String getNombre() { return "Drenadoras"; }
    
    @Override
    public void alAplicar(ContextoBatalla ctx, Pokemon objetivo) {
        // El efecto se aplica automáticamente al añadirse a la lista
    }
    
    @Override
    public int alFinalDeTurno(ContextoBatalla ctx, Pokemon objetivo, Pokemon beneficiario) {
        int drenaje = Math.max(1, objetivo.getHpMaximo() / 16); // 1/16 del HP máximo
        objetivo.recibirDaño(drenaje);
        beneficiario.curar(drenaje);
        
        // Animar las HP bars
        if (objetivo == ctx.pokemonJugador) {
            ctx.hpJugador.animarHp(objetivo.getHpActual());
            ctx.hpOponente.animarHp(beneficiario.getHpActual());
        } else {
            ctx.hpOponente.animarHp(objetivo.getHpActual());
            ctx.hpJugador.animarHp(beneficiario.getHpActual());
        }
        
        return drenaje;
    }
    
    @Override
    public String getMensajeFinalDeTurno(Pokemon objetivo) {
        return "¡Las Drenadoras absorben la energía de " + objetivo.getNombre() + "!";
    }
    
    @Override
    public boolean estaTerminado(Pokemon objetivo) {
        return objetivo.estaDebilitado();
    }
}