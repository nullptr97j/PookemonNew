package io.github.utp.batalla.estados;

import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import io.github.utp.batalla.ContextoBatalla;
import io.github.utp.batalla.ControladorBatalla;
import io.github.utp.escenas.Estadio;
import io.github.utp.sistemas.cinematica.AccionPaso;
import io.github.utp.sistemas.cinematica.Cinematica;
import io.github.utp.sistemas.transiciones.TransicionFade;

public class EstadoFinBatalla implements EstadoBatalla {
    private final ControladorBatalla controlador;
    private final boolean victoria;
    private Cinematica cinematicaFin;
    
    public EstadoFinBatalla(ControladorBatalla controlador, boolean victoria) {
        this.controlador = controlador;
        this.victoria = victoria;
    }
    
    @Override
    public void entrar() {
        ContextoBatalla ctx = controlador.getContexto();
        ctx.menuBatalla.ocultar();
        
        String mensaje = victoria 
            ? "¡" + ctx.pokemonOponente.getNombre() + " se debilitó! ¡Ganaste la batalla!"
            : "¡" + ctx.pokemonJugador.getNombre() + " se debilitó! Perdiste la batalla.";
        
        cinematicaFin = new Cinematica();
        cinematicaFin.add(new AccionPaso(() -> {
            ctx.pasoDialogo.marcarComenzado();
            ctx.cajaDialogo.onMensajes(new String[] { mensaje });
        }));
        cinematicaFin.add(ctx.pasoDialogo);
        cinematicaFin.add(new AccionPaso(() -> {
            // TO-DO: Agregar cinematica de ganar o perder
            //ctx.gestorEscenas.cambiarConTransicion(Estadio.FABRICA, new TransicionFade());
        }));
        cinematicaFin.comenzar();
    }
    
    @Override
    public void salir() {}
    
    @Override
    public void actualizar(float dt) {
        if (cinematicaFin != null) {
            cinematicaFin.actualizar(dt);
        }
    }
    
    @Override
    public void dibujar(SpriteBatch batch) {}
}