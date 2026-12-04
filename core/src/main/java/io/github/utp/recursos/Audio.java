package io.github.utp.recursos;

public class Audio {
    public static Sonido NOTIFICACION_SFX;
    public static Sonido CLICK_SFX;
    public static Sonido PIKACHU_SFX;
    public static Sonido BULBASAUR_SFX;
    public static Sonido CHARMANDER_SFX;
    public static Sonido GOLPE_SFX, GOLPE_DEBIL, GOLPE_CRITICO;
    public static Sonido BAJAR_STATS_SFX;

    public static Musica CURACION_MUS;
    public static Musica MENU_MUS;
    public static Musica BATALLA_MUS;
    public static Musica OPONENTE_MUS;
    public static Musica VICTORIA_MUS;

    public static void cargar() {
        NOTIFICACION_SFX = new Sonido("notificacion.wav");
        CLICK_SFX = new Sonido("click.wav");

        PIKACHU_SFX = new Sonido("pikachu.ogg");
        BULBASAUR_SFX = new Sonido("bulbasaur.ogg");
        CHARMANDER_SFX = new Sonido("charmander.ogg");

        BAJAR_STATS_SFX = new Sonido("bajar_stats.ogg");
        
        GOLPE_SFX = new Sonido("golpe.ogg");
        GOLPE_DEBIL = new Sonido("golpe_debil.ogg");
        GOLPE_CRITICO = new Sonido("golpe_critico.ogg");

        MENU_MUS = new Musica("menu_mus");
        BATALLA_MUS = new Musica("batalla_mus");
        OPONENTE_MUS = new Musica("oponente_mus");
        VICTORIA_MUS = new Musica("victoria_mus");
        CURACION_MUS = new Musica("curacion_mus");
    }
}