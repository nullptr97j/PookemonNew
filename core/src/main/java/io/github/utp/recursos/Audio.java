package io.github.utp.recursos;

public class Audio {
    public static Sonido NOTIFICACION_SFX;
    public static Sonido CLICK_SFX;
    public static Musica MENU_MUS;
    public static Musica BATALLA_MUS;

    public static void cargar() {
        NOTIFICACION_SFX = new Sonido("notificacion.wav");
        CLICK_SFX = new Sonido("click.wav");

        MENU_MUS = new Musica("menu_mus.ogg");
        BATALLA_MUS = new Musica("batalla_mus.ogg");
    }
}
