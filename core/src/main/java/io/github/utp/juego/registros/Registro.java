package io.github.utp.juego.registros;

import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;

public class Registro<T> {
    private Set<T> entradas = new LinkedHashSet<>();

    public void agregarEntrada(T entrada) {
        entradas.add(entrada);
    }

    public void removerEntrada(T entrada) {
        entradas.remove(entrada);
    }

    public Iterator<T> iterator() {
        return entradas.iterator();
    }
}
