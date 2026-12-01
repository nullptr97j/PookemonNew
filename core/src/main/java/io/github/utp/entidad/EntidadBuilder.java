package io.github.utp.entidad;
import io.github.utp.sistemas.Textura;

public class EntidadBuilder {
    public float x = 0.0f, y = 0.0f;
    public int escalaX = 1, escalaY = 1;
    public boolean voltearX = false, voltearY = false;
    public boolean visible = true;

    public EntidadBuilder() {}

    public EntidadBuilder conPosicion(float x, float y) {
        this.x = x;
        this.y = y;
        return this;
    }

    public EntidadBuilder conEscala(int escala) {
        return conEscala(escala, escala);
    }

    public EntidadBuilder conEscala(int escalaX, int escalaY) {
        this.escalaX = escalaX;
        this.escalaY = escalaY;
        return this;
    }

    public EntidadBuilder conVoltear(boolean voltearX, boolean voltearY) {
        this.voltearX = voltearX;
        this.voltearY = voltearY;
        return this;
    }

    public EntidadBuilder conVisible(boolean visible) {
        this.visible = visible;
        return this;
    }

    public Entidad construir(Textura textura) {
        return new Entidad(this, textura);
    }
}
