package io.github.utp.sistemas.cinematica;

public interface CinemaPaso {
    public void comenzar();
    public void actualizar(float dt);
    public boolean terminado();
    public default boolean necesitaIngreso() {
        return false;
    }
    public default void terminar() {}
}