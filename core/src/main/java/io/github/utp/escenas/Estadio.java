package io.github.utp.escenas;

import io.github.utp.entidad.*;
import io.github.utp.juego.Escena;
import io.github.utp.juego.Juego;
import io.github.utp.recursos.Sprites;

public class Estadio extends Escena {
    private Juego juego;

    public Estadio(Juego juego) {
        this.juego = juego;
    }

    @Override    
    public void mostrar() {
        setFondo(Sprites.ESTADIO);
        entidades.add(
            new Jugador(
                juego.getEntrada(),
                juego.getSkinElejido()
            )
        );

        entidades.add(
            new Oponente(juego)
        );
    }
}