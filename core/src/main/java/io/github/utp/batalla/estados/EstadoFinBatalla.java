package io.github.utp.batalla.estados;

import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import io.github.utp.batalla.ContextoBatalla;
import io.github.utp.batalla.ControladorBatalla;
import io.github.utp.entidad.PokemonSprite;
import io.github.utp.escenas.SeleccionMenu;
import io.github.utp.recursos.Audio;
import io.github.utp.sistemas.cinematica.AccionPaso;
import io.github.utp.sistemas.cinematica.Cinematica;
import io.github.utp.sistemas.cinematica.EsperaPaso;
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

        PokemonSprite pokemonDerrotado = victoria 
            ? ctx.spritePkmOponente
            : ctx.spritePkmJugador;
        
        String mensaje = victoria 
            ? "¡" + ctx.pokemonOponente.getNombre() + " enemigo se debilitó! ¡Ganaste la batalla!"
            : "¡" + ctx.pokemonJugador.getNombre() + " se debilitó! Perdiste la batalla.";

        cinematicaFin = new Cinematica();
        pokemonDerrotado.agregarAnimacionMorir(cinematicaFin);
        cinematicaFin.add(new AccionPaso(() -> {
            ctx.pasoDialogo.marcarComenzado();
            ctx.cajaDialogo.onMensajes(new String[] { mensaje });
        }));

        cinematicaFin.add(ctx.pasoDialogo)
            .add(new AccionPaso(() -> {
                if (victoria) {
                    Audio.VICTORIA_MUS.reproducir(true);
                }
            }));
        float metaX = ctx.spriteOponente.getPosicionBase().x;
        if (!victoria) {
            metaX += 20.0f;
        }
        cinematicaFin.add(
            ctx.spriteOponente.moverX(metaX)
        );
        cinematicaFin.add(new AccionPaso(() -> {
            ctx.pasoDialogo.marcarComenzado();
            if (victoria) {
                ctx.cajaDialogo.onMensajes(new String[] {
                    "Vaya... ¡No sabía que eras tan buen entrenador!",
                    "No me contento, ¡Tengamos una revancha!"
                });
            }
            else {
                ctx.cajaDialogo.onMensajes(new String[] {
                    "Wow, ¡lo hiciste excelente!",
                    "Mejor suerte para la próxima.",
                    "¿Quieres una revancha?"
                });
            }
        }));
        cinematicaFin.add(ctx.pasoDialogo);
        cinematicaFin.add(
            new AccionPaso(() -> {
                ctx.pasoDialogo.marcarComenzado();
                Audio.CURACION_MUS.reproducir();
                ctx.cajaDialogo.onMensajes(new String[] {
                    "La vida de tus Pokémones ha sido restaurada."
                });
            })
        );
        cinematicaFin
            .add(ctx.pasoDialogo)
            .add(new EsperaPaso(0.2f))
            .add(
                new AccionPaso(() -> {
                    ctx.gestorEscenas.cambiarConTransicion(
                        SeleccionMenu.FABRICA,
                        new TransicionFade()
                    );
                })
            );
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