package io.github.utp.juego.pokemon.movimientos;

import com.badlogic.gdx.math.Interpolation;

import io.github.utp.batalla.CalculadoraDaño;
import io.github.utp.batalla.ContextoBatalla;
import io.github.utp.batalla.HpCaja;
import io.github.utp.batalla.CalculadoraDaño.Efectividad;
import io.github.utp.entidad.PokemonSprite;
import io.github.utp.juego.pokemon.Pokemon;
import io.github.utp.juego.pokemon.Tipo;
import io.github.utp.recursos.Sonido;
import io.github.utp.sistemas.cinematica.AccionPaso;
import io.github.utp.sistemas.cinematica.Cinematica;
import io.github.utp.sistemas.cinematica.EsperaPaso;
import io.github.utp.sistemas.cinematica.MoverPaso;
import io.github.utp.sistemas.cinematica.ParaleloPaso;
import io.github.utp.sistemas.cinematica.SecuenciaPaso;
import io.github.utp.sistemas.cinematica.TweenPaso;

public class MovimientoDaño implements Movimiento {
    private final String nombre;
    private final Tipo tipo;
    private final int potencia;
    private final int precision;
    private final int ppMaximo;
    private boolean ataqueEspecial = false;
    private int pp;

    public MovimientoDaño(String nombre, Tipo tipo, int potencia, int precision, int pp) {
        this.nombre = nombre;
        this.tipo = tipo;
        this.potencia = potencia;
        this.precision = precision;
        this.pp = pp;
        this.ppMaximo = pp;
    }

    public MovimientoDaño marcarAtaqueEspecial(boolean ataqueEspecial) {
        this.ataqueEspecial = ataqueEspecial;
        return this;
    }

    public boolean esEspecial() {
        return ataqueEspecial;
    }

    @Override public void reiniciar() {
        pp = ppMaximo;
    }

    @Override public String getNombre() {
        return nombre;
    }
    
    public int getPotencia() {
        return potencia;
    }

    @Override public int getPrecision() {
        return precision;
    }

    @Override public int getPp() {
        return pp;
    }

    @Override public int getPpMaximo() {
        return ppMaximo;
    }

    @Override 
    public Tipo getTipo() {
        return tipo;
    }

    @Override
    public void gastarPp() { if (this.pp > 0) this.pp--; }
    
    @Override
    public boolean tienePp() { return this.pp > 0; }

    @Override
    public void ejecutar(ContextoBatalla ctx, Cinematica cinematica, boolean esJugador) {
        PokemonSprite spriteAtacante = ctx.getAtacante(esJugador);
        PokemonSprite spriteDefensor = ctx.getDefensor(esJugador);
        Pokemon atacante = spriteAtacante.getPokemon();
        Pokemon defensor = spriteDefensor.getPokemon();

        float posX = spriteAtacante.x;
        float desplazamiento = esJugador ? 20f : -20f;;

        // Animacion
        cinematica.add(new MoverPaso(posX, posX + desplazamiento, 250f, x -> spriteAtacante.x = x));
        cinematica.add(new MoverPaso(posX + desplazamiento, posX, 250f, x -> spriteAtacante.x = x));

        // Aplicar daño, sonido y mensaje de efectividad
        cinematica.add(
            new ParaleloPaso(
                new AccionPaso(() -> {
                    Efectividad efectividad = CalculadoraDaño.calcularEfectividad(defensor, this);
                    int daño = CalculadoraDaño.calcularDaño(atacante, defensor, this, efectividad);
                    defensor.recibirDaño(daño);

                    // Animar HP barra
                    HpCaja hpDefensor = esJugador ? ctx.hpOponente : ctx.hpJugador;
                    hpDefensor.animarHp(defensor.getHpActual());

                    // Sonido según efectividad
                    Sonido sonido = efectividad.obtenerSonidoDeAtaque();
                    if (sonido != null) sonido.reproducir();

                    // Mensaje de efectividad si aplica
                    String mensaje = efectividad.obtenerMensajeEfectividad();
                    if (!mensaje.isEmpty()) {
                        ctx.pasoDialogo.marcarComenzado();
                        ctx.cajaDialogo.onMensajes(new String[] { mensaje });
                    }
                }),
                new SecuenciaPaso(
                    new EsperaPaso(0.1f),
                    new AccionPaso(() -> spriteDefensor.setOpacidad(0.0f)),
                    new EsperaPaso(0.1f),
                    new AccionPaso(() -> spriteDefensor.setOpacidad(1.0f)),

                    new EsperaPaso(0.1f),
                    new AccionPaso(() -> spriteDefensor.setOpacidad(0.0f)),
                    new EsperaPaso(0.1f),
                    new AccionPaso(() -> spriteDefensor.setOpacidad(1.0f)),

                    new EsperaPaso(0.1f),
                    new AccionPaso(() -> spriteDefensor.setOpacidad(0.0f)),
                    new EsperaPaso(0.1f),
                    new AccionPaso(() -> spriteDefensor.setOpacidad(1.0f))
                )
            )
        );

        cinematica.add(ctx.pasoDialogo);
        cinematica.add(new EsperaPaso(0.3f));
    }
}