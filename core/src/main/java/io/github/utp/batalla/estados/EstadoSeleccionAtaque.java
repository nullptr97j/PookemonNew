package io.github.utp.batalla.estados;

import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import io.github.utp.batalla.ContextoBatalla;
import io.github.utp.batalla.ControladorBatalla;
import io.github.utp.juego.pokemon.movimientos.Movimiento;

public class EstadoSeleccionAtaque implements EstadoBatalla {
    private final ControladorBatalla controlador;

    public EstadoSeleccionAtaque(ControladorBatalla controlador) {
        this.controlador = controlador;
    }

    @Override
    public void entrar() {
        ContextoBatalla ctx = controlador.getContexto();
        ctx.menuBatalla.mostrarMenuAtaques((Movimiento movimiento) -> {
            ctx.setMovimientoJugador(movimiento);
            ctx.menuBatalla.ocultar();
            controlador.cambiarEstado(new EstadoEjecutandoTurno(controlador));
        });
    }

    @Override
    public void salir() {}

    @Override
    public void actualizar(float dt) {}

    @Override
    public void dibujar(SpriteBatch batch) {}
}