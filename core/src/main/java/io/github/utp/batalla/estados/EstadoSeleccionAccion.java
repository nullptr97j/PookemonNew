package io.github.utp.batalla.estados;

import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import io.github.utp.batalla.ContextoBatalla;
import io.github.utp.batalla.ControladorBatalla;

public class EstadoSeleccionAccion implements EstadoBatalla {
    private final ControladorBatalla controlador;

    public EstadoSeleccionAccion(ControladorBatalla controlador) {
        this.controlador = controlador;
    }

    @Override
    public void entrar() {
        ContextoBatalla ctx = controlador.getContexto();
        ctx.spritePkmJugador.getAnimacionFlotar().activar();
        ctx.hpJugador.getAnimacionFlotar().activar();

        ctx.menuBatalla.mostrarMenuPrincipal(
            () -> controlador.cambiarEstado(new EstadoSeleccionAtaque(controlador)),
            () -> {
                // TO-DO: Agregar mensaje que prohibe huir
                //ctx.menuBatalla.ocultar();
                //ctx.gestorEscenas.cambiarConTransicion(Estadio.FABRICA, new TransicionFade());
            }
        );
    }

    @Override
    public void salir() {}

    @Override
    public void actualizar(float dt) {}

    @Override
    public void dibujar(SpriteBatch batch) {}
}