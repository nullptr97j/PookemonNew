package io.github.utp.sistemas.cinematica;

public class AccionPaso implements CinemaPaso {
    private final Runnable action;
    private boolean done;

    public AccionPaso(Runnable action) { this.action = action; }

    public void comenzar() { action.run(); done = true; }
    public void actualizar(float delta) {}
    public boolean terminado() { return done; }
}