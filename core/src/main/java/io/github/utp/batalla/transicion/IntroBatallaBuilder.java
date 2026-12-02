package io.github.utp.batalla.transicion;

import com.badlogic.gdx.math.Interpolation;
import com.badlogic.gdx.math.Vector2;

import io.github.utp.Consts;
import io.github.utp.batalla.MenuBatalla;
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
import io.github.utp.sistemas.cinematica.SecuenciaPaso;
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
    private JugadorSkin jugadorSkin, oponenteSkin;
    private Entidad miniPokebola;
    private DialogoPaso pasoDialogo;
    private PokemonSprite pokemonJugador;
    private PokemonSprite pokemonOponente;
    private Entidad flashBlanco;
    private MenuBatalla menuBatalla;

    private static final float VELOCIDAD_CORTINA = 100.0f;
    private static final float VELOCIDAD_PASTO = 120.0f;

    public IntroBatallaBuilder conCinematica(Cinematica cinematica) { this.cinematica = cinematica; return this; }
    public IntroBatallaBuilder conCortina(CortinaVertical cortina) { this.cortina = cortina; return this; }
    public IntroBatallaBuilder conPastoOponente(Entidad pastoOponente) { this.pastoOponente = pastoOponente; return this; }
    public IntroBatallaBuilder conPastoJugador(Entidad pastoJugador) { this.pastoJugador = pastoJugador; return this; }
    public IntroBatallaBuilder conJugadorBatalla(SpriteAnimado jugadorBatalla) { this.jugadorBatalla = jugadorBatalla; return this; }
    public IntroBatallaBuilder conOponenteBatalla(Entidad oponenteBatalla) { this.oponenteBatalla = oponenteBatalla; return this; }
    public IntroBatallaBuilder conParticulas(ParticulasViento particulas) { this.particulas = particulas; return this; }
    public IntroBatallaBuilder conCajaDialogo(CajaDialogo cajaDialogo) { this.cajaDialogo = cajaDialogo; return this; }
    public IntroBatallaBuilder conJugadorSkin(JugadorSkin jugadorSkin) { this.jugadorSkin = jugadorSkin; return this; }
    public IntroBatallaBuilder conOponenteSkin(JugadorSkin oponenteSkin) { this.oponenteSkin = oponenteSkin; return this; }
    public IntroBatallaBuilder conMiniPokebola(Entidad miniPokebola) { this.miniPokebola = miniPokebola; return this; }
    public IntroBatallaBuilder conPasoDialogo(DialogoPaso pasoDialogo) { this.pasoDialogo = pasoDialogo; return this; }
    public IntroBatallaBuilder conPokemonJugador(PokemonSprite pokemonJugador) { this.pokemonJugador = pokemonJugador; return this; }
    public IntroBatallaBuilder conPokemonOponente(PokemonSprite pokemonOponente) { this.pokemonOponente = pokemonOponente; return this; }
    public IntroBatallaBuilder conFlashBlanco(Entidad flashBlanco) { this.flashBlanco = flashBlanco; return this; }
    public IntroBatallaBuilder conMenuBatalla(MenuBatalla menuBatalla) { this.menuBatalla = menuBatalla; return this; }

    public Cinematica construir(
        float offsetJugadorX, float offsetJugadorY,
        float offsetOponenteX, float offsetOponenteY,
        float pastoOponenteX, float pastoJugadorX, float pastoJugadorY
    ) {
        animarAperturaCortina();
        animarEntradaPastosYEntrenadores(offsetJugadorX, offsetOponenteX, pastoOponenteX, pastoJugadorX);
        animarDialogoInicial();
        animarLanzamientoPokemonOponente(offsetOponenteX, pastoOponenteX);
        animarDialogoFinal();
        animarLanzamientoPokemonJugador(offsetJugadorX, offsetJugadorY, pastoJugadorX, pastoJugadorY);

        return cinematica;
    }

    private void animarAperturaCortina() {
        cinematica.add(new MoverPaso(
            0.0f, Consts.ALTO / 2.0f,
            VELOCIDAD_CORTINA,
            cortina::setApertura
        ));
        cinematica.add(new EsperaPaso(0.08f));
    }

    private void animarEntradaPastosYEntrenadores(
        float offsetJugadorX, float offsetOponenteX,
        float pastoOponenteX, float pastoJugadorX
    ) {
        cinematica.add(new ParaleloPaso(
            // Pasto y entrenador oponente (usando coordenadas absolutas de destino)
            new MoverPaso(pastoOponente.x, pastoOponenteX, VELOCIDAD_PASTO, x -> pastoOponente.x = x),
            new MoverPaso(oponenteBatalla.x, pastoOponenteX + offsetOponenteX, VELOCIDAD_PASTO, x -> oponenteBatalla.x = x),
            
            // Pasto y entrenador jugador
            new MoverPaso(pastoJugador.x, pastoJugadorX, VELOCIDAD_PASTO, x -> pastoJugador.x = x),
            new MoverPaso(jugadorBatalla.x, pastoJugadorX + offsetJugadorX, VELOCIDAD_PASTO, x -> jugadorBatalla.x = x),
            
            // Partículas de viento
            new TweenPaso(0.5f, 0.0f, 2.0f, Interpolation.linear, particulas::setOpacidad)
        ));
    }

    private void animarDialogoInicial() {
        String titulo = oponenteSkin.getTitulo();

        cinematica.add(new AccionPaso(() -> {
            pasoDialogo.comenzar();
            cajaDialogo.setOnCerrar(() -> pasoDialogo.marcarTerminado());
            cajaDialogo.onMensajes(new String[] {
                "¡" + titulo + " te ha retado a una batalla!",
                "¡" + titulo + " sacó a " + oponenteSkin.getPokemonElegido().getNombre() + "!"
            });
            cajaDialogo.setSaltable(false);
        }));
        cinematica.add(pasoDialogo);
    }

    private void animarLanzamientoPokemonOponente(float offsetOponenteX, float pastoOponenteX) {
        float oponenteFinalX = pastoOponenteX + offsetOponenteX;

        // Aparece la mini pokebola
        cinematica.add(new AccionPaso(() -> {
            Textura sprite = oponenteSkin.getSprite();
            miniPokebola.x = oponenteBatalla.x + sprite.getAncho() / 2 - miniPokebola.textura.getAncho() / 2;
            miniPokebola.y = oponenteBatalla.y + sprite.getAlto() - miniPokebola.textura.getAlto();
            miniPokebola.visible = true;
        }));

        cinematica.add(new EsperaPaso(0.2f));

        // La pokebola se abre
        cinematica.add(new AccionPaso(() -> {
            miniPokebola.textura = Sprites.MINI_POKEBOLA_ABRIR;
        }));

        cinematica.add(new EsperaPaso(0.1f));

        // Flash blanco antes de que aparezca el Pokémon
        cinematica.add(new AccionPaso(() -> {
            flashBlanco.visible = true;
        }));
        cinematica.add(new EsperaPaso(0.1f));

        // El pokemon aparece
        cinematica.add(new AccionPaso(() -> {
            flashBlanco.visible = false;
            miniPokebola.visible = false;
            pokemonOponente.mostrar(oponenteFinalX, oponenteBatalla.y);
        }));

        // El entrenador sale corriendo
        cinematica.add(new MoverPaso(
            oponenteFinalX,
            Consts.ANCHO + 50f,
            100f,
            x -> oponenteBatalla.x = x
        ));

        cinematica.add(new EsperaPaso(0.3f));
    }

    private void animarDialogoFinal() {
        cinematica.add(new AccionPaso(() -> {
            pasoDialogo.comenzar();
            cajaDialogo.setOnCerrar(() -> pasoDialogo.marcarTerminado());
            cajaDialogo.setSaltable(false);
            cajaDialogo.onMensajes(new String[] {
                "¡Vamos, " + jugadorSkin.getPokemonElegido().getNombre() + "!"
            });
        }));
        cinematica.add(pasoDialogo);
    }

    private void animarLanzamientoPokemonJugador(float offsetJugadorX, float offsetJugadorY, float pastoJugadorX, float pastoJugadorY) {
        float jugadorFinalX = pastoJugadorX + offsetJugadorX;
        float jugadorFinalY = pastoJugadorY + offsetJugadorY;
        Vector2 miniPokebolaPosicion = new Vector2(
            -35.0f,
            jugadorFinalY - 20.0f
        );

        // Preparar el lanzamiento
        cinematica.add(new AccionPaso(() -> {
            miniPokebola.x = miniPokebolaPosicion.x;
            miniPokebola.y = miniPokebolaPosicion.y;

            miniPokebola.textura = Sprites.MINI_POKEBOLA;
            miniPokebola.visible = false;

            jugadorBatalla.reproducir(JugadorSkin.ANIM_BATALLA);
        }));

        // El jugador sale a la izquierda y la pokebola viaja al pasto
        cinematica.add(new ParaleloPaso(
            new MoverPaso(jugadorFinalX, -75f, 105f, x -> jugadorBatalla.x = x),
            new MoverPaso(miniPokebolaPosicion.x, pastoJugadorX + 60f, 100f, x -> miniPokebola.x = x),
            new MoverPaso(miniPokebolaPosicion.y, miniPokebolaPosicion.y + 75f, 70f, y -> miniPokebola.y = y),

            new SecuenciaPaso(
                new EsperaPaso(0.4f),
                new AccionPaso((() -> {
                    miniPokebola.visible = true;
                }))
            )
        ));

        // La pokebola "golpea" el suelo y se abre
        cinematica.add(new AccionPaso(() -> {
            miniPokebola.textura = Sprites.MINI_POKEBOLA_ABRIR;
        }));
        cinematica.add(new EsperaPaso(0.15f));

        // Flash blanco antes de que aparezca el Pokémon del jugador
        cinematica.add(new AccionPaso(() -> {
            flashBlanco.visible = true;
        }));
        cinematica.add(new EsperaPaso(0.1f));

        // Aparece el Pokémon del jugador
        cinematica.add(new AccionPaso(() -> {
            flashBlanco.visible = false;
            miniPokebola.visible = false;
            pokemonJugador.mostrar(36, 48);
        }));
        cinematica.add(new EsperaPaso(0.25f));

        cinematica.add(new AccionPaso(() -> {
            menuBatalla.mostrarMenuPrincipal();
        }));
    }
}