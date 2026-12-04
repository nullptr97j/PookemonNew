package io.github.utp.batalla;

import com.badlogic.gdx.math.MathUtils;

import io.github.utp.juego.pokemon.Estadisticas;
import io.github.utp.juego.pokemon.Pokemon;
import io.github.utp.juego.pokemon.movimientos.MovimientoDaño;
import io.github.utp.recursos.Audio;
import io.github.utp.recursos.Sonido;

public class CalculadoraDaño {
    public enum Efectividad {
        Debil(0.5f, "No es muy efectivo..."),
        Normal(1.0f, ""),
        Critico(2.0f, "¡Es súper efectivo!");

        private final float valor;
        private final String mensaje;

        Efectividad(float valor, String mensaje) {
            this.valor = valor;
            this.mensaje = mensaje;
        }

        public float valor() { return valor; }
        public String obtenerMensajeEfectividad() { return mensaje; }

        public Sonido obtenerSonidoDeAtaque() {
            switch (this) {
                case Normal: return Audio.GOLPE_SFX;
                case Debil: return Audio.GOLPE_DEBIL;
                case Critico: return Audio.GOLPE_CRITICO;
                default: return null;
            }
        }
    }

    public static Efectividad calcularEfectividad(Pokemon defensor, MovimientoDaño movimiento) {
        return movimiento.getTipo().obtenerEfectividadContra(defensor.getTipo());
    }

    public static int calcularDaño(Pokemon atacante, Pokemon defensor, MovimientoDaño movimiento, Efectividad efectividad) {
        Estadisticas atacanteEstadisticas = atacante.getEstadisticas();
        Estadisticas defensorEstadisticas = defensor.getEstadisticas();

        int nivel = atacante.getNivel();
        int ataque = movimiento.esEspecial() ? atacanteEstadisticas.ataqueEspecial : atacanteEstadisticas.ataque;
        int defensa = movimiento.esEspecial() ? defensorEstadisticas.defensaEspecial : defensorEstadisticas.defensa;
        int potencia = movimiento.getPotencia();

        float daño = (((2.0f * nivel / 5.0f + 2.0f) * potencia * ataque / defensa) / 50.0f + 2.0f);
        float random = 0.85f + (float)(MathUtils.random() * 0.15);
        daño *= random * efectividad.valor();

        return Math.max(1, (int) daño);
    }
}