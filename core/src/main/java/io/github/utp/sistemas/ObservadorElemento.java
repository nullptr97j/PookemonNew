package io.github.utp.sistemas;

import io.github.utp.ui.Elemento;

public interface ObservadorElemento {
    void onConfirmar(Elemento elemento); 
    void onSeleccionado(Elemento elemento);
}
