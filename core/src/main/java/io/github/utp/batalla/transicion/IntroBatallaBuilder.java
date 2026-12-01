package io.github.utp.batalla.transicion;

import java.util.List;

import com.badlogic.gdx.math.Interpolation;
import io.github.utp.Consts;
import io.github.utp.entidad.Entidad;
import io.github.utp.entidad.PokemonSprite;
import io.github.utp.entidad.SpriteAnimado;
import io.github.utp.juego.JugadorSkin;
import io.github.utp.recursos.Sprites;
import io.github.utp.sistemas.Textura;
import io.github.utp.sistemas.cinematica.AccionPaso;
import io.github.utp.sistemas.cinematica.Cinematica;
import io.github.utp.sistemas.cinematica.DialogoPaso;
import io.github.utp.sistemas.cinematica.EsperaPaso;
import io.github.utp.sistemas.cinematica.MoverPaso;
import io.github.utp.sistemas.cinematica.ParaleloPaso;
import io.github.utp.sistemas.cinematica.TweenPaso;
import io.github.utp.ui.CajaDialogo;

public class IntroBatallaBuilder {
    private Cinematica cinematica;
    private CortinaVertical cortina;
    private Entidad pastoOponente;
    private Entidad pastoJugador;

    private SpriteAnimado jugadorBatalla;
    private Entidad oponenteBatalla;

    private ParticulasViento particulas;
    private CajaDialogo cajaDialogo;
    private JugadorSkin oponenteSkin;

    private List<Entidad> entidades;
    private Entidad miniPokebola;
    private DialogoPaso pasoDialogo;

    private PokemonSprite pokemonJugador;
    private PokemonSprite pokemonOponente;

    private static final float VELOCIDAD_CORTINA = 100.0f; 
    private static final float VELOCIDAD_PASTO = 120.0f;

    public IntroBatallaBuilder conCinematica(Cinematica cinematica) {
        this.cinematica = cinematica;
        return this;
    }
    public IntroBatallaBuilder conCortina(CortinaVertical cortina) {
        this.cortina = cortina;
        return this;
    }
    public IntroBatallaBuilder conPastoOponente(Entidad pastoOponente) {
        this.pastoOponente = pastoOponente;
        return this;
    }
    public IntroBatallaBuilder conPastoJugador(Entidad pastoJugador) {
        this.pastoJugador = pastoJugador;
        return this;
    }
    public IntroBatallaBuilder conJugadorBatalla(SpriteAnimado jugadorBatalla) {
        this.jugadorBatalla = jugadorBatalla;
        return this;
    }
    public IntroBatallaBuilder conOponenteBatalla(Entidad oponenteBatalla) {
        this.oponenteBatalla = oponenteBatalla;
        return this;
    }
    public IntroBatallaBuilder conParticulas(ParticulasViento particulas) {
        this.particulas = particulas;
        return this;
    }
    public IntroBatallaBuilder conCajaDialogo(CajaDialogo cajaDialogo) {
        this.cajaDialogo = cajaDialogo;
        return this;
    }
    public IntroBatallaBuilder conOponenteSkin(JugadorSkin oponenteSkin) {
        this.oponenteSkin = oponenteSkin;
        return this;
    }
    public IntroBatallaBuilder conEntidades(List<Entidad> entidades) {
        this.entidades = entidades;
        return this;
    }

    public IntroBatallaBuilder conMiniPokebola(Entidad miniPokebola) {
        this.miniPokebola = miniPokebola;
        return this;
    }

    public IntroBatallaBuilder conPasoDialogo(DialogoPaso pasoDialogo) {
        this.pasoDialogo = pasoDialogo;
        return this;
    }

    public IntroBatallaBuilder conPokemonJugador(PokemonSprite pokemonJugador) {
        this.pokemonJugador = pokemonJugador;
        return this;
    }

    public IntroBatallaBuilder conPokemonOponente(PokemonSprite pokemonOponente) {
        this.pokemonOponente = pokemonOponente;
        return this;
    }

    public Cinematica construir(
        float offsetJugadorX, float offsetJugadorY,
        float offsetOponenteX, float offsetOponenteY,
        float pastoOponenteX, float pastoJugadorX
    ) {
        String titulo = oponenteSkin.getTitulo();
        float oponenteFinalX = pastoOponenteX + offsetOponenteX;

        cinematica
            .add(new MoverPaso(0.0f, Consts.ALTO / 2.0f, VELOCIDAD_CORTINA, cortina::setApertura))
            .add(new EsperaPaso(0.08f))
            .add(new ParaleloPaso(
                new MoverPaso(pastoOponente.x, pastoOponenteX, VELOCIDAD_PASTO, x -> pastoOponente.x = x),
                new MoverPaso(oponenteBatalla.x, pastoOponenteX + offsetOponenteX, VELOCIDAD_PASTO, x -> oponenteBatalla.x = x),
                new MoverPaso(pastoJugador.x, pastoJugadorX, VELOCIDAD_PASTO, x -> pastoJugador.x = x),
                new MoverPaso(jugadorBatalla.x, pastoJugadorX + offsetJugadorX, VELOCIDAD_PASTO, x -> jugadorBatalla.x = x),
                new TweenPaso(0.5f, 0.0f, 2.0f, Interpolation.linear, particulas::setOpacidad)
            ))
            
            .add(new AccionPaso(() -> {
                pasoDialogo.comenzar();
                cajaDialogo.setOnCerrar(() -> pasoDialogo.marcarTerminado());
                cajaDialogo.onMensajes(new String[] {
                    "¡" + titulo + " te ha retado a una batalla!",
                    "¡" + titulo + " sacó a [Pokemon]!"
                });
                cajaDialogo.setSaltable(false);
            }))
            .add(pasoDialogo)
            
            // animacion de lanzamiento
            .add(new AccionPaso(() -> {
                // Aparece la mini pokebola a los pies del oponente
                Textura sprite = oponenteSkin.getSprite();
                miniPokebola.x = oponenteBatalla.x + sprite.getAncho() / 2 - miniPokebola.textura.getAncho() / 2;
                miniPokebola.y = oponenteBatalla.y + sprite.getAlto() - miniPokebola.textura.getAlto();
                miniPokebola.visible = true;
            }))
            .add(new EsperaPaso(0.2f))
            .add(new ParaleloPaso(
                // La pokebola se abre (cambio de textura)
                new AccionPaso(() -> {
                    miniPokebola.textura = Sprites.MINI_POKEBOLA_ABRIR;
                })
            ))
            .add(new AccionPaso(() -> {
                pokemonOponente.mostrar(miniPokebola.x, miniPokebola.y);
            }))
            .add(
                // El entrenador sale corriendo a la DERECHA
                new MoverPaso(
                    oponenteFinalX,
                    Consts.ANCHO + 50f,
                    100f, 
                    x -> oponenteBatalla.x = x
                )
            )
            .add(new EsperaPaso(0.3f))
            .add(new AccionPaso(() -> {
                pasoDialogo.comenzar();
                cajaDialogo.setOnCerrar(() -> pasoDialogo.marcarTerminado());
                cajaDialogo.setSaltable(false);
                cajaDialogo.onMensajes(new String[] {
                    "¡Vamos, [Pokemon]!"
                });
            }))
            .add(pasoDialogo);
            
        return cinematica;
    }}