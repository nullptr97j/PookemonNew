package io.github.utp.recursos;

import io.github.utp.entidad.Jugador;
import io.github.utp.juego.JugadorSkin;

public class Recursos {
    private static Recursos instancia = null;
    private Fuente fuente;
    private JugadorSkin[] skins;
    private JugadorSkin skinElegida;

    public void cargar() {
        fuente = new Fuente(
            Sprites.FUENTE,
            "ABCDEFGHIJKLMNOPQRSTUVWXYZ" + 
            "abcdefghijklmnopqrstuvwxyz" +
            ">:ÁÉÍÓÚÜÑáéíóúüñ./()¡!¿?=;<>+-" +
            "0123456789, "
        );
        
        skins = new JugadorSkin[] {
                new JugadorSkin(
                        "Brendan",
                        Jugador.Genero.Hombre,
                        Sprites.JUGADOR_HOMBRE_SPRITE,
                        Sprites.JUGADOR_HOMBRE_FRAMES,
                        Sprites.JUGADOR_HOMBRE_BATALLA_FRAMES
                    ),
                new JugadorSkin(
                        "May",
                        Jugador.Genero.Mujer,
                        Sprites.JUGADOR_MUJER_SPRITE,
                        Sprites.JUGADOR_MUJER_FRAMES,
                        Sprites.JUGADOR_MUJER_BATALLA_FRAMES
                    )
        };
    }

    public static void setInstancia(Recursos recursos) {
        Recursos.instancia = recursos;
    }

    public static Recursos getInstancia() {
        return instancia;
    }
    
    public Fuente getFuente() { return fuente; }

    public void setFuente(Fuente fuente) {
        this.fuente = fuente;
    }

    public JugadorSkin getSkin(Jugador.Genero genero) {
        return skins[genero.ordinal()];
    }

    public void elegirJugador(Jugador.Genero genero) {
        skinElegida = getSkin(genero);
    }

    public JugadorSkin[] getSkins() {
        return skins;
    }

    public void setSkins(JugadorSkin[] skins) {
        this.skins = skins;
    }

    public JugadorSkin getSkinElegida() {
        return skinElegida;
    }

    public JugadorSkin getSkinOponente() {
        return skins[skinElegida.getGenero().opuesto().ordinal()];
    }

    public void setSkinElegida(JugadorSkin skinElegida) {
        this.skinElegida = skinElegida;
    }
}