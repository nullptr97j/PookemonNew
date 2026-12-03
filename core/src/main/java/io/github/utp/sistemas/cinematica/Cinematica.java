package io.github.utp.sistemas.cinematica;

import java.util.ArrayList;
import java.util.Arrays;

public class Cinematica {
    private ArrayList<CinemaPaso> pasos = new ArrayList<>();
    private int index = 0;
    private CinemaPaso actual;
    private boolean terminado = false;
    private boolean corriendo = false;

    public Cinematica add(CinemaPaso paso) {
        pasos.add(paso);
        return this;
    }

    public int getConteoPasos() {
        return pasos.size();
    }

    public Cinematica insertar(CinemaPaso... nuevos) {
        pasos.addAll(index, Arrays.asList(nuevos));
        return this;
    }

    public void resetear() {
        pasos.clear();
        terminado = true;
        corriendo = false;
        actual = null;
    }

    public void comenzar() {
        index = 0;
        terminado = false;
        corriendo = true;
        avanzar();
    }

    public void forzarTerminar() {
        while (corriendo && !terminado && actual != null) {
            actualizar(1.0f / 60.0f);
            if (actual.necesitaIngreso()) {
                break;
            }
        }
    }

    public void actualizar(float dt) {
        if (terminado || actual == null) return;
        actual.actualizar(dt);
        
        if (actual.terminado()) {
            actual.terminar();
            avanzar();
        }
    }

    private void avanzar() {
        if (index >= pasos.size()) {
            resetear();
            return;
        }
        actual = pasos.get(index++);
        actual.comenzar();
    }

    public boolean corriendo() { return corriendo; }
    public boolean terminado() { return terminado; }
}
