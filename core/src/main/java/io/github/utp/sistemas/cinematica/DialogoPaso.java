package io.github.utp.sistemas.cinematica;

public class DialogoPaso implements CinemaPaso {
    private boolean terminado = false;

    public void marcarComenzado() {
        terminado = false;
    }

    public void comenzar() {}

    public void actualizar(float dt) {
        // No hace nada, solo espera
    }

    public boolean necesitaIngreso() {
        return true;
    }

    public boolean terminado() { 
        return terminado; 
    }

    // Lo llama la CajaDialogo cuando el jugador cierra el ultimo mensaje
    public void marcarTerminado() { 
        terminado = true; 
    }
}