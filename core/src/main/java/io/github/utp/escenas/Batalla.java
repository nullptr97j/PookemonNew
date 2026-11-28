package io.github.utp.escenas;

import io.github.utp.juego.Escena;
import io.github.utp.juego.Juego;
import io.github.utp.recursos.Sprites;
import io.github.utp.sistemas.FabricaEscena;

public class Batalla extends Escena {
    public static final FabricaEscena FABRICA = (juego, gestor) -> 
        new Batalla(
            juego
        );

    public Batalla(
        Juego juego
    ) {
    }

    @Override
    public void mostrar() {
        setFondo(Sprites.BATALLA_FONDO);
    }
}