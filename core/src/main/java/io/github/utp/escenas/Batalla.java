package io.github.utp.escenas;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import io.github.utp.Consts;
import io.github.utp.batalla.transicion.IntroBatallaBuilder;
import io.github.utp.batalla.transicion.ParticulasViento;
import io.github.utp.batalla.AnimacionFlotar;
import io.github.utp.batalla.ContextoBatalla;
import io.github.utp.batalla.ControladorBatalla;
import io.github.utp.batalla.HpCaja;
import io.github.utp.batalla.HpCajaJugador;
import io.github.utp.batalla.HpCajaOponente;
import io.github.utp.batalla.MenuBatalla;
import io.github.utp.batalla.estados.EstadoSeleccionAccion;
import io.github.utp.batalla.transicion.CortinaVertical;
import io.github.utp.entidad.Entidad;
import io.github.utp.entidad.EntidadBuilder;
import io.github.utp.entidad.PokemonSprite;
import io.github.utp.entidad.SpriteAnimado;
import io.github.utp.juego.Entrada;
import io.github.utp.juego.Escena;
import io.github.utp.juego.JugadorSkin;
import io.github.utp.recursos.Fuente;
import io.github.utp.recursos.Recursos;
import io.github.utp.recursos.Sprites;
import io.github.utp.sistemas.FabricaEscena;
import io.github.utp.sistemas.GestorEscenas;
import io.github.utp.sistemas.Textura;
import io.github.utp.sistemas.cinematica.Cinematica;
import io.github.utp.sistemas.cinematica.DialogoPaso;
import io.github.utp.ui.CajaDialogo;
import io.github.utp.ui.CajaDialogoBuilder;
import io.github.utp.ui.Ui;

public class Batalla extends Escena {
    public static final FabricaEscena FABRICA = (juego, gestor) ->
        new Batalla(juego.getEntrada(), juego.getUi(), Recursos.getInstancia().getFuente(), gestor);

    private static final float PASTO_OPONENTE_X = 112.0f;
    private static final float PASTO_OPONENTE_Y = 48.0f;
    private static final float PASTO_JUGADOR_X  = 0.0f;
    private static final float PASTO_JUGADOR_Y  = 101.0f;
    private static final float VELOCIDAD_PARTICULAS = 200.0f;

    private final Entrada entrada;
    private final Ui ui;
    private final Fuente fuente;
    private final GestorEscenas gestor;

    private final CortinaVertical cortina = new CortinaVertical();
    private Cinematica intro;

    private Entidad pastoOponente;
    private Entidad pastoJugador;
    private ParticulasViento particulas;
    private SpriteAnimado jugadorBatalla;
    private Entidad oponenteBatalla;
    private CajaDialogo cajaDialogo;

    private MenuBatalla menuBatalla;
    private PokemonSprite pokemonJugador;
    private PokemonSprite pokemonOponente;
    private Entidad flashBlanco;
    private ControladorBatalla controlador;

    private HpCajaJugador hpJugador;
    private HpCaja hpOponente;
    private DialogoPaso pasoDialogo;

    public Batalla(Entrada entrada, Ui ui, Fuente fuente, GestorEscenas gestor) {
        this.entrada = entrada;
        this.ui = ui;
        this.fuente = fuente;
        this.gestor = gestor;
    }

    @Override
    public void mostrar() {
        setFondo(Sprites.FONDO_BATALLA);
        cortina.cerrar();

        Recursos recursos = Recursos.getInstancia();
        JugadorSkin skinJugador = recursos.getSkinElegida();
        JugadorSkin skinOponente = recursos.getSkinOponente();

        int anchoPasto = Sprites.PASTO.getAncho();
        int altoPasto = Sprites.PASTO.getAlto();
        Textura jugadorSprite = skinJugador.getAnimacionesBatalla().getFrames()[0];

        int anchoJugador = jugadorSprite.getAncho();
        int altoJugador = jugadorSprite.getAlto();
        int anchoOponente = skinOponente.getSprite().getAncho();
        int altoOponente = skinOponente.getSprite().getAlto();

        // Instanciar entidades
        pastoOponente = new EntidadBuilder().conPosicion(-anchoPasto, PASTO_OPONENTE_Y).construir(Sprites.PASTO);
        pastoJugador = new EntidadBuilder().conPosicion(Consts.ANCHO, PASTO_JUGADOR_Y).construir(Sprites.PASTO);

        float offsetJugadorX = (anchoPasto - anchoJugador) / 2.0f;
        float offsetJugadorY = altoPasto / 2.0f - altoJugador;
        float offsetOponenteX = (anchoPasto - anchoOponente) / 2.0f;
        float offsetOponenteY = altoPasto / 2.0f - altoOponente;

        jugadorBatalla = new SpriteAnimado(
            new EntidadBuilder().conPosicion(pastoJugador.x + offsetJugadorX, pastoJugador.y + offsetJugadorY),
            skinJugador.getAnimacionesBatalla()
        );
        jugadorBatalla.reproducir(JugadorSkin.ANIM_BATALLA, true);
        jugadorBatalla.setBucle(false);
        jugadorBatalla.pausar();

        oponenteBatalla = new EntidadBuilder()
            .conPosicion(pastoOponente.x + offsetOponenteX, pastoOponente.y + offsetOponenteY)
            .construir(skinOponente.getSprite());

        particulas = new ParticulasViento(new EntidadBuilder().conPosicion(0, 60), Sprites.PARTICULAS, VELOCIDAD_PARTICULAS);

        cajaDialogo = new CajaDialogoBuilder()
            .conSprite(Sprites.CAJA_DIALOGO_BATALLA)
            .conFlechaSprite(Sprites.FLECHA_BATALLA)
            .conTextoColor(new Color(0xfffbffff))
            .conBordeColor(new Color(0x6b5973ff))
            .conMarginX(0)
            .conMarginY(0)
            .conPersistente(true)
            .construir(entrada);

        pasoDialogo = new DialogoPaso();
        cajaDialogo.setOnCerrar(() -> pasoDialogo.marcarTerminado());

        Entidad miniPokebola = new EntidadBuilder()
            .conVisible(false)
            .construir(Sprites.MINI_POKEBOLA);

        pokemonJugador = new PokemonSprite(
            skinJugador.getPokemonElegido(),
            false
        );

        pokemonOponente = new PokemonSprite(
            skinOponente.getPokemonElegido(),
            true
        );

        flashBlanco = new EntidadBuilder()
            .conEscala(Consts.ANCHO, Consts.ALTO)
            .conVisible(false)
            .construir(Sprites.PIXEL_BLANCO);

        Fuente fuenteMini = recursos.getFuenteMini();
        hpOponente = new HpCajaOponente(
            skinOponente,
            fuenteMini
        );

        hpJugador = new HpCajaJugador(
            skinJugador,
            fuenteMini
        );

        entidades.add(pastoOponente);
        entidades.add(pastoJugador);
        entidades.add(particulas);
        entidades.add(oponenteBatalla);
        entidades.add(jugadorBatalla);
        entidades.add(miniPokebola);
        entidades.add(flashBlanco);
        entidades.add(pokemonJugador);
        entidades.add(pokemonOponente);
        entidades.add(hpOponente);
        entidades.add(hpJugador);
        entidades.add(cajaDialogo);

        this.menuBatalla = new MenuBatalla(
            ui, entrada,
            cajaDialogo, fuente,
            hpJugador, hpOponente,
            pokemonJugador
        );

        // Intro builder
        intro = new IntroBatallaBuilder()
            .conCinematica(new Cinematica())
            .conCortina(cortina)
            .conPastoOponente(pastoOponente)
            .conPastoJugador(pastoJugador)
            .conJugadorBatalla(jugadorBatalla)
            .conOponenteBatalla(oponenteBatalla)
            .conParticulas(particulas)
            .conCajaDialogo(cajaDialogo)

            .conJugadorSkin(skinJugador)
            .conOponenteSkin(skinOponente)

            .conMiniPokebola(miniPokebola)
            .conPasoDialogo(pasoDialogo)

            .conPokemonJugador(pokemonJugador)
            .conPokemonOponente(pokemonOponente)
            .conMenuBatalla(menuBatalla)

            .conFlashBlanco(flashBlanco)
            .construir(
                offsetJugadorX, offsetJugadorY, 
                offsetOponenteX, offsetOponenteY, 
                PASTO_OPONENTE_X, PASTO_JUGADOR_X, PASTO_JUGADOR_Y
            );
            
        intro.comenzar();
    }

    @Override
    public void actualizar(float dt) {
        if (gestor.hayTransicionActiva())
            return;

        intro.actualizar(dt);

        if (intro.terminado() && controlador == null) {
            controlador = new ControladorBatalla(
                    new ContextoBatalla(
                            pokemonJugador.getPokemon(),
                            pokemonOponente.getPokemon(),
                            pokemonJugador,
                            pokemonOponente,
                            hpJugador,
                            hpOponente,
                            cajaDialogo,
                            menuBatalla,
                            intro,
                            pasoDialogo,
                            gestor
                        )
                    );
            controlador.cambiarEstado(
                new EstadoSeleccionAccion(controlador)
            );
        }

        if (controlador != null) {
            controlador.actualizar(dt);
        }

        super.actualizar(dt);
        menuBatalla.actualizar(dt);
    }

    @Override
    public void dibujar(SpriteBatch batch) {
        super.dibujar(batch);
        cortina.dibujar(batch);
        menuBatalla.dibujar(batch);
    }

    public boolean introTerminada() {
        return intro != null && intro.terminado();
    }
}