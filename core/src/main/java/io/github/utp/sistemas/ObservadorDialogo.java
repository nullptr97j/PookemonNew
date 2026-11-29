package io.github.utp.sistemas;

public interface ObservadorDialogo {
    void onMensajes(String mensajes[]);
    void setSaltable(boolean saltable);
}