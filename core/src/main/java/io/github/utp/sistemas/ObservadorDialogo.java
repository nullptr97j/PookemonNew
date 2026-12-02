package io.github.utp.sistemas;

public interface ObservadorDialogo {
    void onMensajes(String mensajes[]);
    void setTexto(String texto);
    void setSaltable(boolean saltable);
}