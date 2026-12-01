package io.github.utp.juego;

public interface ObservadorAnimando {
    default void onReproducir() {}
    default void onPausar() {}
    default void onTerminar() {}
}
