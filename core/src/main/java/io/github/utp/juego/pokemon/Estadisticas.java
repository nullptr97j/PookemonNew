package io.github.utp.juego.pokemon;

public class Estadisticas {
    public int hp;
    public int nivel;
    public int ataque;
    public int defensa;
    public int ataqueEspecial;
    public int defensaEspecial;
    public int velocidad;

    public Estadisticas(int hp, int nivel, int ataque, int defensa, int ataqueEspecial, int defensaEspecial, int velocidad) {
        this.hp = hp;
        this.nivel = nivel;
        this.ataque = ataque;
        this.defensa = defensa;
        this.ataqueEspecial = ataqueEspecial;
        this.defensaEspecial = defensaEspecial;
        this.velocidad = velocidad;
    }

    public Estadisticas() {}

    public Estadisticas copiar() {
        return new Estadisticas(hp, nivel, ataque, defensa, ataqueEspecial, defensaEspecial, velocidad);
    }
}