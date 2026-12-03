package io.github.utp.juego.pokemon;

import io.github.utp.Consts;
import io.github.utp.juego.Animaciones;
import io.github.utp.juego.pokemon.movimientos.Movimiento;
import io.github.utp.recursos.Sonido;
import io.github.utp.sistemas.Textura;

public class PokemonBuilder {
    private Animaciones animacionesFrente;
    private Textura spriteDetras;
    private Sonido grito;
    private Estadisticas estadisticas;
    private String nombre = "sin nombre";
    private Movimiento[] movimientos = new Movimiento[4];
    private Tipo tipo = Tipo.NORMAL;

    public PokemonBuilder(Textura[] framesFrente, Textura spriteDetras, Sonido grito) {
        this.animacionesFrente = new Animaciones(framesFrente);
        this.spriteDetras = spriteDetras;
        this.grito = grito;
        this.estadisticas = new Estadisticas();
        animacionesFrente.setTiempoFrame(Consts.DEBUG_MODE ? 1 : 4);
        animacionesFrente.agregarAnimacion(Pokemon.ANIM_INTRO, 0, framesFrente.length);
    }

    public PokemonBuilder conHp(int hp) { this.estadisticas.hp = hp; return this; }
    public PokemonBuilder conNivel(int nivel) { this.estadisticas.nivel = nivel; return this; }
    public PokemonBuilder conAtaque(int ataque) { this.estadisticas.ataque = ataque; return this; }
    public PokemonBuilder conDefensa(int defensa) { this.estadisticas.defensa = defensa; return this; }
    public PokemonBuilder conAtaqueEspecial(int ataqueEspecial) { this.estadisticas.ataqueEspecial = ataqueEspecial; return this; }
    public PokemonBuilder conDefensaEspecial(int defensaEspecial) { this.estadisticas.defensaEspecial = defensaEspecial; return this; }
    public PokemonBuilder conVelocidad(int velocidad) { this.estadisticas.velocidad = velocidad; return this; }
    public PokemonBuilder conNombre(String nombre) { this.nombre = nombre; return this; }

    public PokemonBuilder conTipo(Tipo tipo) {
        this.tipo = tipo;
        return this;
    }
    
    public PokemonBuilder conMovimientos(Movimiento... movimientos) {
        for (int i = 0; i < Math.min(4, movimientos.length); i++) {
            this.movimientos[i] = movimientos[i];
        }
        return this;
    }

    public Animaciones getAnimacionesFrente() { return animacionesFrente; }
    public Textura getSpriteDetras() { return spriteDetras; }
    public Sonido getGrito() { return grito; }
    public Estadisticas getEstadisticas() { return estadisticas; }
    public String getNombre() { return nombre; }
    public Movimiento[] getMovimientos() { return movimientos; }
    public Tipo getTipo() { return tipo; }
}