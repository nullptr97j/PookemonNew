package io.github.utp.sistemas.cinematica;

public interface CinemaPaso {
    public void comenzar();
    public void actualizar(float dt);
    public boolean terminado();
    public default void terminar() {}
}