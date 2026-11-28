package io.github.utp.entidad;

import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.math.Interpolation;

import io.github.utp.Consts;
import io.github.utp.juego.JugadorSkin;
import io.github.utp.recursos.Audio;
import io.github.utp.recursos.Sprites;
import io.github.utp.sistemas.Direccion;
import io.github.utp.sistemas.ObservadorDialogo;
import io.github.utp.sistemas.cinematica.AccionPaso;
import io.github.utp.sistemas.cinematica.Cinematica;
import io.github.utp.sistemas.cinematica.DialogoPaso;
import io.github.utp.sistemas.cinematica.EsperaPaso;
import io.github.utp.sistemas.cinematica.MoverPaso;
import io.github.utp.sistemas.cinematica.TweenPaso;

public class Oponente extends Humano {
    private JugadorSkin skinOponente;
    private Jugador jugador;
    private Cinematica cinematica;
    private boolean notadoJugador = false;
    private boolean mostrarNotificacion = false;

    private ObservadorDialogo observadorDialogo;

    private static final float POSICION_ENFRENTAMIENTO_X = 80.0f;
    private float altertaY = 16.0f;

    public Oponente(
        Cinematica cinematica,
        JugadorSkin skinOponente,
        Jugador jugador,
        DialogoPaso pasoDialogo
    ) {
        super(
            new EntidadBuilder()
                .conPosicion(Consts.ANCHO - Jugador.POSICION_INICIAL_X - 15.0f, Jugador.POSICION_INICIAL_Y),
            skinOponente.getAnimaciones()
        );
        aplicarDireccion(Direccion.DERECHA, false);

        float destinoX = Consts.ANCHO - Jugador.POSICION_INICIAL_X - POSICION_ENFRENTAMIENTO_X - 4.0f;
        this.jugador = jugador;
        this.cinematica = cinematica;
        cinematica
        .add(new AccionPaso(() -> {
            Audio.NOTIFICACION_SFX.reproducir();
            aplicarDireccion(Direccion.IZQUIERDA, false);
            mostrarNotificacion = true;
        }))
        .add(new TweenPaso(
            altertaY, altertaY+16.0f,
            0.3f,
            Interpolation.swingIn,
            (y) -> this.altertaY = y
        ))
        .add(new TweenPaso(
            altertaY+16.0f, altertaY,
            0.3f,
            Interpolation.swingOut,
            (y) -> this.altertaY = y
        ))
        .add(new EsperaPaso(0.3f))
        .add(new AccionPaso(() -> {
            mostrarNotificacion = false;
            aplicarDireccion(Direccion.IZQUIERDA, true);
        }))
        .add(
            new MoverPaso(
                x, destinoX,
                Humano.VELOCIDAD,
                (x) -> this.x = x
            )
        )
        .add(new AccionPaso(() -> {
            setBucle(false);
            int oponenteY = (int)this.y;
            int jugadorY = (int)jugador.y;
            if (jugadorY > oponenteY) {
                aplicarDireccion(Direccion.ABAJO, true);
            }
            else if (jugadorY < oponenteY) {
                aplicarDireccion(Direccion.ARRIBA, true);
            }

            if (jugadorY != y) {
                cinematica.add(
                    new MoverPaso(
                        y, jugadorY,
                        Humano.VELOCIDAD,
                        (y) -> this.y = y
                    )
                )
                .add(new EsperaPaso(0.1f))
                .add(new AccionPaso(() -> {
                    aplicarDireccion(Direccion.IZQUIERDA, false);
                }));
            }
        }))
        .add(new AccionPaso(() -> {
            notificarDialogo(new String[] {
                "¡Hola, " + jugador.getSkin().getNombre() + "!",
                "¡Que gusto verte en el estadio Pokémon!",
                "¿Hm, Te gustaría tener una batalla Pokémon?",
                "¡Claro! Preparate, ¡he estado entrenando!"
            });
        }))
        .add(pasoDialogo);
    }

    public void setObservadorDialogo(ObservadorDialogo observadorDialogo) {
        this.observadorDialogo = observadorDialogo;
    }

    
    private void notificarDialogo(String mensajes[]) {
        if (this.observadorDialogo != null) {
            this.observadorDialogo.onMensajes(mensajes);
        }
    }

    public void actualizar(float dt) {
        super.actualizar(dt);
        if (!notadoJugador && jugador.x > POSICION_ENFRENTAMIENTO_X) {
            cinematica.comenzar();
            notadoJugador = true;
        }
    }

    @Override
    public void dibujar(SpriteBatch batch) {
        super.dibujar(batch);

        if (mostrarNotificacion) {
            Sprites.ALERTA.dibujar(
                batch,
                (int)x, (int)(y-altertaY)
            );
        }
    }
}