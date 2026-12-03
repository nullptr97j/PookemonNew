package io.github.utp.sistemas;

import java.util.function.Consumer;

import io.github.utp.ui.Elemento;

public class ObservadorConfirmar implements ObservadorElemento {
    private Consumer<Elemento> consumidor;

    public ObservadorConfirmar(Consumer<Elemento> consumidor) {
        this.consumidor = consumidor;
    }

    @Override 
    public void onConfirmar(Elemento elemento) {
        consumidor.accept(elemento);
    }

    @Override 
    public void onSeleccionado(Elemento elemento) {}
}
