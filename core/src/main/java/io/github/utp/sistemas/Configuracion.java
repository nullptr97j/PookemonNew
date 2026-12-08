package io.github.utp.sistemas;

public class Configuracion {
    private float volumen = 0.25f;

    //SINGLETON

    // Atributo privado
    private static Configuracion singleton;

    // Constructor privado
    private Configuracion() {
    }

    // Metodo estático para obtener la instancia
    public static Configuracion getInstancia() {
        if (singleton == null) {
            singleton = new Configuracion();
        }
        return singleton;
    }

    public void setVolumen(float volumen) {
        this.volumen = volumen;
    }

    public float getVolumen() {
        return volumen;
    }
}
