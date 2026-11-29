package io.github.utp.batalla.transicion;

import com.badlogic.gdx.math.Interpolation;
import io.github.utp.Consts;
import io.github.utp.entidad.Entidad;
import io.github.utp.entidad.SpriteAnimado;
import io.github.utp.juego.JugadorSkin;
import io.github.utp.sistemas.cinematica.AccionPaso;
import io.github.utp.sistemas.cinematica.Cinematica;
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

    public Cinematica construir(
        float offsetJugadorX, float offsetJugadorY,
        float offsetOponenteX, float offsetOponenteY,
        float pastoOponenteX, float pastoJugadorX
    ) {
        cinematica
            .add(new MoverPaso(0.0f, Consts.ALTO / 2.0f, VELOCIDAD_CORTINA, cortina::setApertura))
            .add(new EsperaPaso(0.08f))
            .add(new ParaleloPaso(
                new MoverPaso(pastoOponente.x, pastoOponenteX, VELOCIDAD_PASTO, x -> pastoOponente.x = x),
                new MoverPaso(oponenteBatalla.x, pastoOponenteX + offsetOponenteX, VELOCIDAD_PASTO, x -> oponenteBatalla.x = x),
                new MoverPaso(pastoJugador.x, pastoJugadorX, VELOCIDAD_PASTO, x -> pastoJugador.x = x),
                new MoverPaso(jugadorBatalla.x, pastoJugadorX + offsetJugadorX, VELOCIDAD_PASTO, x -> jugadorBatalla.x = x),

                new TweenPaso(0.5f, 0.0f, 0.5f, Interpolation.linear, particulas::setOpacidad)
            ))
            .add(new AccionPaso(() -> {
                cajaDialogo.onMensajes(new String[] {
                    "¡" + oponenteSkin.getTitulo() + " te ha retado a una batalla!",
                    "¡" + oponenteSkin.getTitulo() + " sacó a [inserte nombre de pokemon aquí]!",
                    // En este punto, el entrenador hace su animacion de sacar a su pokemon
                    "¡Vamos, [inserte nombre de pokemon aquí]!",
                    // Aquí comienza la batalla de por sí
                });
            }));
            
        return cinematica;
    }
}