package io.github.utp.batalla.estados;

import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import io.github.utp.batalla.ContextoBatalla;
import io.github.utp.batalla.ControladorBatalla;

public class EstadoVerificandoFin implements EstadoBatalla {
    private final ControladorBatalla controlador;
    
    public EstadoVerificandoFin(ControladorBatalla controlador) {
        this.controlador = controlador;
    }
    
    @Override
    public void entrar() {
        ContextoBatalla ctx = controlador.getContexto();
        
        if (ctx.pokemonJugador.estaDebilitado()) {
            controlador.cambiarEstado(new EstadoFinBatalla(controlador, false));
        } else if (ctx.pokemonOponente.estaDebilitado()) {
            controlador.cambiarEstado(new EstadoFinBatalla(controlador, true));
        } else {
            controlador.cambiarEstado(new EstadoSeleccionAccion(controlador));
        }
    }
    
    @Override
    public void salir() {}
    
    @Override
    public void actualizar(float dt) {}
    
    @Override
    public void dibujar(SpriteBatch batch) {}
}