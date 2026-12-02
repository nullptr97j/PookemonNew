package io.github.utp.sistemas.cinematica;

import java.util.Arrays;
import java.util.List;

public class SecuenciaPaso implements CinemaPaso {
    private final List<CinemaPaso> pasos;
    private int indiceActual = 0;

    public SecuenciaPaso(CinemaPaso... pasos) {
        this.pasos = Arrays.asList(pasos);
    }

    @Override
    public void comenzar() {
        indiceActual = 0;
        if (!pasos.isEmpty()) {
            pasos.get(indiceActual).comenzar();
        }
    }

    @Override
    public void actualizar(float dt) {
        if (indiceActual >= pasos.size()) return;

        CinemaPaso pasoActual = pasos.get(indiceActual);
        pasoActual.actualizar(dt);

        // Cuando el paso actual termina, avanzamos al siguiente
        if (pasoActual.terminado()) {
            indiceActual++;
            if (indiceActual < pasos.size()) {
                pasos.get(indiceActual).comenzar();
            }
        }
    }

    @Override
    public boolean terminado() {
        return indiceActual >= pasos.size();
    }

    @Override
    public void terminar() {
        for (CinemaPaso paso : pasos) {
            paso.terminar();
        }
    }
}