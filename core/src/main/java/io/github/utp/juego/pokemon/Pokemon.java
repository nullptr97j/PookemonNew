package io.github.utp.juego.pokemon;

import io.github.utp.juego.Animaciones;
import io.github.utp.juego.pokemon.movimientos.Movimiento;
import io.github.utp.recursos.Sonido;
import io.github.utp.sistemas.Textura;

public class Pokemon {
    public static final String ANIM_INTRO = "intro";

    private Animaciones animacionesFrente;
    private Textura spriteDetras;
    private Sonido grito;
    private Estadisticas estadisticas;
    private String nombre;
    private Tipo tipo;
    private int hpActual;
    private Movimiento[] movimientos;

    public Pokemon(PokemonBuilder builder) {
        this.animacionesFrente = builder.getAnimacionesFrente();
        this.spriteDetras = builder.getSpriteDetras();
        this.grito = builder.getGrito();
        this.estadisticas = builder.getEstadisticas();
        this.hpActual = estadisticas.hp;
        this.nombre = builder.getNombre();
        this.movimientos = builder.getMovimientos();
        this.tipo = builder.getTipo();
    }

    public Estadisticas getEstadisticas() { return estadisticas; }
    public int getHpActual() { return hpActual; }
    public int getHpMaximo() { return estadisticas.hp; }
    public int getNivel() { return estadisticas.nivel; }
    public String getNombre() { return nombre; }
    public Movimiento[] getMovimientos() { return movimientos; }
    
    public void iniciarBatalla() { this.hpActual = estadisticas.hp; }
    
    public void recibirDaño(int daño) {
        this.hpActual = Math.max(0, hpActual - daño);
    }
    
    public boolean estaDebilitado() { return hpActual <= 0; }
    
    public Animaciones getAnimacionesFrente() { return animacionesFrente; }
    public Textura getSpriteDetras() { return spriteDetras; }
    public Sonido getGrito() { return grito; }
    public Tipo getTipo() { return tipo; }
}