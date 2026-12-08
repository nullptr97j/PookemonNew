package io.github.utp.juego.pokemon.movimientos;

import java.util.List;
import io.github.utp.batalla.ContextoBatalla;
import io.github.utp.entidad.PokemonSprite;
import io.github.utp.juego.pokemon.Pokemon;
import io.github.utp.juego.pokemon.Tipo;
import io.github.utp.recursos.Audio;
import io.github.utp.sistemas.cinematica.AccionPaso;
import io.github.utp.sistemas.cinematica.Cinematica;
import io.github.utp.sistemas.cinematica.EsperaPaso;
import io.github.utp.sistemas.cinematica.MoverPaso;
import io.github.utp.sistemas.cinematica.ParaleloPaso;
import io.github.utp.sistemas.cinematica.TweenPaso;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.math.Interpolation;

public class MovimientoEstado implements Movimiento {
    private final String nombre;
    private final Tipo tipo;
    private final int precision;
    private int pp;
    private final List<CambioStat> cambios;
    private final int ppMaximo;

    public static class CambioStat {
        public final boolean esUsuario;
        public final Stat stat;
        public final int etapas;

        public CambioStat(boolean esUsuario, Stat stat, int etapas) {
            this.esUsuario = esUsuario;
            this.stat = stat;
            this.etapas = etapas;
        }
    }

    public enum Stat {
        ATAQUE, DEFENSA, ATAQUE_ESPECIAL, DEFENSA_ESPECIAL, VELOCIDAD
    }

    public MovimientoEstado(String nombre, Tipo tipo, int precision, int pp, List<CambioStat> cambios) {
        this.nombre = nombre;
        this.tipo = tipo;
        this.precision = precision;
        this.pp = pp;
        this.ppMaximo = pp;
        this.cambios = cambios;
    }

    @Override public String getNombre() { return nombre; }
    @Override public Tipo getTipo() { return tipo; }
    @Override public int getPrecision() { return precision; }
    @Override public int getPp() { return pp; }
    @Override public int getPpMaximo() { return ppMaximo; }
    @Override public void gastarPp() { if (pp > 0) pp--; }
    @Override public boolean tienePp() { return pp > 0; }

    @Override public void reiniciar() {
        pp = ppMaximo;
    }

    @Override
    public void ejecutar(ContextoBatalla ctx, Cinematica cinematica, boolean esJugador) {
        PokemonSprite spriteAtacante = ctx.getAtacante(esJugador);
        PokemonSprite spriteDefensor = ctx.getDefensor(esJugador);
        Pokemon objetivo = ctx.getDefensor(esJugador).getPokemon();
        Pokemon usuario = spriteDefensor.getPokemon();

        // Movimiento de ataque de estado al pokemon
        float posY = spriteAtacante.y;
        float desplazamiento = esJugador ? 5f : 3f;

        cinematica.add(new MoverPaso(posY, posY + desplazamiento, 40f, y -> spriteAtacante.y = y));
        cinematica.add(new MoverPaso(posY + desplazamiento, posY, 40f, y -> spriteAtacante.y = y));
        // 3 parpadeos de aura
        for (int i = 0; i < 3; i++) {
            cinematica.add(new ParaleloPaso(
                new TweenPaso(1.0f, 0.3f, 0.2f, Interpolation.linear, a -> spriteDefensor.setAura(a)),
                new TweenPaso(0.3f, 1.0f, 0.2f, Interpolation.linear, a -> spriteDefensor.setAura(a))
            ));
        }

        cinematica.add(
            new AccionPaso(() -> {
                for (CambioStat cambio : cambios) {
                    Pokemon target = cambio.esUsuario ? usuario : objetivo;
                    aplicarCambio(target, cambio.stat, cambio.etapas);
                }
                Audio.BAJAR_STATS_SFX.reproducir();
            })
        );

        cinematica.add(new AccionPaso(() -> {
            spriteDefensor.setColor(Color.WHITE);
            ctx.pasoDialogo.marcarComenzado();
            ctx.cajaDialogo.onMensajes(new String[] { generarMensajeEfecto(usuario, objetivo) });
        }));
        cinematica.add(ctx.pasoDialogo);
        cinematica.add(new EsperaPaso(0.3f));
    }

    private void aplicarCambio(Pokemon p, Stat stat, int etapas) {
        float multiplicador = 1.0f + (etapas * 0.25f);
        if (multiplicador < 0.25f) multiplicador = 0.25f;
        if (multiplicador > 4.0f) multiplicador = 4.0f;

        var stats = p.getEstadisticas();
        switch (stat) {
            case ATAQUE: stats.ataque = (int)(stats.ataque * multiplicador); break;
            case DEFENSA: stats.defensa = (int)(stats.defensa * multiplicador); break;
            case ATAQUE_ESPECIAL: stats.ataqueEspecial = (int)(stats.ataqueEspecial * multiplicador); break;
            case DEFENSA_ESPECIAL: stats.defensaEspecial = (int)(stats.defensaEspecial * multiplicador); break;
            case VELOCIDAD: stats.velocidad = (int)(stats.velocidad * multiplicador); break;
        }
    }

    private String generarMensajeEfecto(Pokemon usuario, Pokemon objetivo) {
        if (cambios.isEmpty()) return "¡Pero no tuvo efecto!";
        CambioStat cambio = cambios.get(0);
        Pokemon target = cambio.esUsuario ? usuario : objetivo;
        String statNombre = cambio.stat.toString().toLowerCase().replace('_', ' ');
        String direccion = cambio.etapas > 0 ? "subió" : "bajó";
        String intensidad = Math.abs(cambio.etapas) >= 2 ? " mucho" : "";
        return "¡El " + statNombre + " de " + target.getNombre() + " " + direccion + intensidad + "!";
    }
}