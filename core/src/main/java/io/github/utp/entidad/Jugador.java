package io.github.utp.entidad;

import io.github.utp.Consts;
import io.github.utp.juego.Entrada;
import io.github.utp.juego.JugadorSkin;
import io.github.utp.juego.Entrada.Boton;
import io.github.utp.recursos.EstadioMapa;
import io.github.utp.sistemas.Direccion;
import io.github.utp.sistemas.cinematica.Cinematica;

public class Jugador extends Humano {
    public enum Genero {
        Hombre,
        Mujer;

        public Genero opuesto() {
            switch (this) {
                case Hombre:
                    return Mujer;

                case Mujer:
                    return Hombre;
            }
            return null;
        }

        public String getTitulo() {
            switch (this) {
                case Hombre:
                    return "Entrenador";

                case Mujer:
                    return "Entrenadora";
            }
            return null;
        }
    }

    private static float HITBOX_ANCHO = 15.0f;
    private static float HITBOX_LARGO = 6.0f;

    private final Entrada entrada;
    private final Cinematica cinematica;
    private final JugadorSkin skin;

    private Direccion direccionActual = Direccion.NINGUNA;

    public Jugador(
        Entrada entrada,
        Cinematica cinematica,
        JugadorSkin skin
    ) {
        super(
            new EntidadBuilder().conPosicion(POSICION_INICIAL_X, POSICION_INICIAL_Y),
            skin.getAnimaciones()
        );
        this.entrada = entrada;
        this.cinematica = cinematica;
        this.skin = skin;
        aplicarDireccion(Direccion.ABAJO, false);
    }

    public boolean checarColisionDireccion(float pieX, float pieY) {
        return EstadioMapa.CAPA_COLISIONES.esSolido(
            (int)Math.floor(pieX/Consts.TILE_TAMANO),
            (int)Math.floor(pieY/Consts.TILE_TAMANO)
        );
    }

    public boolean checarColision(float pieX, float pieY) {
        float mitadHitboxAncho = HITBOX_ANCHO/2.0f;
        float mitadHitboxLargo = HITBOX_LARGO/2.0f;

        return
            checarColisionDireccion(pieX-mitadHitboxAncho, pieY+mitadHitboxLargo)
            || checarColisionDireccion(pieX-mitadHitboxAncho, pieY-mitadHitboxLargo)
            || checarColisionDireccion(pieX+mitadHitboxAncho, pieY+mitadHitboxLargo)
            || checarColisionDireccion(pieX+mitadHitboxAncho, pieY-mitadHitboxLargo);
    }

    @Override
    public void actualizar(float dt) {
        super.actualizar(dt);

        Direccion nueva = leerDireccion();
        if (nueva != direccionActual) {
            aplicarDireccion(nueva, true);
            direccionActual = nueva;
        }

        if (direccionActual != Direccion.NINGUNA) {
            float nuevoX = x + direccionActual.axisX * VELOCIDAD * dt;
            float nuevoY = y + direccionActual.axisY * VELOCIDAD * dt;

            float pieX = nuevoX + 7.5f;
            float pieY = nuevoY + 20.0f;

            if ( !checarColision(pieX, pieY) ) {
                x = nuevoX;
                y = nuevoY;
            }
        }
    }

    /** Lee la intención de movimiento del jugador a partir de la entrada actual. */
    private Direccion leerDireccion() {
        if (cinematica.corriendo()) {
            return Direccion.NINGUNA;
        }

        if (entrada.botonSostenido(Boton.Left))  return Direccion.IZQUIERDA;
        if (entrada.botonSostenido(Boton.Right)) return Direccion.DERECHA;
        if (entrada.botonSostenido(Boton.Up))    return Direccion.ARRIBA;
        if (entrada.botonSostenido(Boton.Down))  return Direccion.ABAJO;
        return Direccion.NINGUNA;
    }

    public JugadorSkin getSkin() {
        return skin;
    }
}