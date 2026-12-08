package io.github.utp.sistemas.cinematica;

public class AccionPaso implements CinemaPaso {
    private final Runnable accion;
    private boolean terminado;

    public AccionPaso(Runnable accion) {
        this.accion = accion;
    }

    public void comenzar() {
        accion.run();
        terminado = true;
    }

    public void actualizar(float delta) {}

    public boolean terminado() {
        return terminado;
    }
}