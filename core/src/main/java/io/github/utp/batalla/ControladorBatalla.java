package io.github.utp.batalla;

import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import io.github.utp.batalla.estados.EstadoBatalla;

public class ControladorBatalla {
    private EstadoBatalla estadoActual;
    private final ContextoBatalla contexto;
    
    public ControladorBatalla(ContextoBatalla contexto) {
        this.contexto = contexto;
    }
    
    public void cambiarEstado(EstadoBatalla nuevoEstado) {
        if (estadoActual != null) {
            estadoActual.salir();
        }
        estadoActual = nuevoEstado;
        estadoActual.entrar();
    }
    
    public void actualizar(float dt) {
        if (estadoActual != null) {
            estadoActual.actualizar(dt);
        }
    }
    
    public void dibujar(SpriteBatch batch) {
        if (estadoActual != null) {
            estadoActual.dibujar(batch);
        }
    }
    
    public ContextoBatalla getContexto() { return contexto; }
    public EstadoBatalla getEstadoActual() { return estadoActual; }
}