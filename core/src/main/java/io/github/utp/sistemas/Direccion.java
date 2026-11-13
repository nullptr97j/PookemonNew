package io.github.utp.sistemas;

/** Enum que centraliza eje y animación de cada dirección. */
public enum Direccion {
    NINGUNA(0, 0),
    IZQUIERDA(-1, 0),
    DERECHA(1, 0),
    ARRIBA(0, -1),
    ABAJO(0, 1);

    public final float axisX;
    public final float axisY;

    Direccion(float axisX, float axisY) {
        this.axisX = axisX;
        this.axisY = axisY;
    }
}