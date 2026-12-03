package io.github.utp.batalla.estados;

import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import io.github.utp.batalla.ContextoBatalla;
import io.github.utp.batalla.ControladorBatalla;
import io.github.utp.batalla.EjecutorMovimiento;
import io.github.utp.batalla.IA;
import io.github.utp.juego.pokemon.Pokemon;
import io.github.utp.juego.pokemon.efectos.Efecto;
import io.github.utp.juego.pokemon.movimientos.Movimiento;
import io.github.utp.sistemas.cinematica.AccionPaso;
import io.github.utp.sistemas.cinematica.Cinematica;

public class EstadoEjecutandoTurno implements EstadoBatalla {
    private final ControladorBatalla controlador;
    private Cinematica turnoCinematica;

    public EstadoEjecutandoTurno(ControladorBatalla controlador) {
        this.controlador = controlador;
    }

    @Override
    public void entrar() {
        ContextoBatalla ctx = controlador.getContexto();

        ctx.spriteJugador.getAnimacionFlotar().desactivar();
        ctx.hpJugador.getAnimacionFlotar().desactivar();

        // El oponente elige un movimiento (IA)
        Movimiento movimientoOponente = IA.elegirMovimiento(ctx.pokemonOponente);
        ctx.setMovimientoOponente(movimientoOponente);

        // Determinar quién ataca primero por velocidad
        boolean jugadorPrimero = ctx.pokemonJugador.getEstadisticas().velocidad
                              >= ctx.pokemonOponente.getEstadisticas().velocidad;

        turnoCinematica = new Cinematica();

        if (jugadorPrimero) {
            EjecutorMovimiento.ejecutar(ctx, turnoCinematica, ctx.getMovimientoJugador(), true);
            // Solo ataca el oponente si el jugador no lo debilitó
            turnoCinematica.add(new AccionPaso(() -> {
                if (!ctx.pokemonOponente.estaDebilitado()) {
                    EjecutorMovimiento.ejecutar(ctx, turnoCinematica, ctx.getMovimientoOponente(), false);
                }
            }));
        } else {
            EjecutorMovimiento.ejecutar(ctx, turnoCinematica, ctx.getMovimientoOponente(), false);
            turnoCinematica.add(new AccionPaso(() -> {
                if (!ctx.pokemonJugador.estaDebilitado()) {
                    EjecutorMovimiento.ejecutar(ctx, turnoCinematica, ctx.getMovimientoJugador(), true);
                }
            }));
        }

        agregarPasosDeEfectos(ctx, ctx.pokemonOponente, ctx.pokemonJugador);
        agregarPasosDeEfectos(ctx, ctx.pokemonJugador, ctx.pokemonOponente);
        
        // Limpiar efectos terminados
        turnoCinematica.add(new AccionPaso(() -> {
            ctx.pokemonJugador.limpiarEfectosTerminados();
            ctx.pokemonOponente.limpiarEfectosTerminados();
        }));
        turnoCinematica.comenzar();
    }

    /**
     * Agrega pasos cinematicos para procesar todos los efectos activos del objetivo.
     */
    private void agregarPasosDeEfectos(ContextoBatalla ctx, Pokemon objetivo, Pokemon beneficiario) {
        for (Efecto efecto : objetivo.getEfectosActivos()) {
            // Aplicar el efecto
            turnoCinematica.add(new AccionPaso(() -> {
                if (!objetivo.estaDebilitado() && !beneficiario.estaDebilitado()) {
                    efecto.alFinalDeTurno(ctx, objetivo, beneficiario);
                }
            }));
            
            // Mostrar mensaje si aplica
            turnoCinematica.add(new AccionPaso(() -> {
                if (!objetivo.estaDebilitado() && !beneficiario.estaDebilitado()) {
                    ctx.pasoDialogo.comenzar();
                    ctx.cajaDialogo.setOnCerrar(() -> ctx.pasoDialogo.marcarTerminado());
                    ctx.cajaDialogo.onMensajes(new String[] { 
                        efecto.getMensajeFinalDeTurno(objetivo) 
                    });
                } else {
                    ctx.pasoDialogo.comenzar();
                    ctx.pasoDialogo.marcarTerminado();
                }
            }));
            turnoCinematica.add(ctx.pasoDialogo);
        }
    }

    @Override
    public void salir() { turnoCinematica = null; }

    @Override
    public void actualizar(float dt) {
        if (turnoCinematica != null) {
            turnoCinematica.actualizar(dt);
            if (turnoCinematica.terminado()) {
                controlador.cambiarEstado(new EstadoVerificandoFin(controlador));
            }
        }
    }

    @Override
    public void dibujar(SpriteBatch batch) {}
}