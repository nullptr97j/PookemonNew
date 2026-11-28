package io.github.utp.sistemas;
import io.github.utp.juego.Escena;
import io.github.utp.juego.Juego;

public interface FabricaEscena {
    Escena construir(Juego juego, GestorEscenas gestor);
}