package io.github.utp.juego.pokemon.efectos;

import io.github.utp.batalla.ContextoBatalla;
import io.github.utp.juego.pokemon.Pokemon;

/**
 * Representa un efecto persistente que se aplica a un Pokemon durante la batalla.
 * Cada efecto sabe como aplicarse, como procesarse al final del turno, y cuándo terminar.
 */
public interface Efecto {
    String getNombre();
    
    // Se llama cuando el efecto se aplica por primera vez al objetivo
    void alAplicar(ContextoBatalla ctx, Pokemon objetivo);
    
    // Se llama al final de cada turno. Retorna el daño/cura aplicada
    int alFinalDeTurno(ContextoBatalla ctx, Pokemon objetivo, Pokemon beneficiario);
    
    // Mensaje que se muestra al procesarse al final del turno
    String getMensajeFinalDeTurno(Pokemon objetivo);
    
    // Indica si el efecto debe removerse
    boolean estaTerminado(Pokemon objetivo);
}