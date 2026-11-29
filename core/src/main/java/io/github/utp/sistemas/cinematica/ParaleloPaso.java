package io.github.utp.sistemas.cinematica;

import java.util.Arrays;
import java.util.List;

public class ParaleloPaso implements CinemaPaso {
    private final List<CinemaPaso> pasos;

    public ParaleloPaso(CinemaPaso... pasos) {
        this.pasos = Arrays.asList(pasos);
    }

    @Override
    public void comenzar() {
        for (CinemaPaso paso : pasos) paso.comenzar();
    }

    @Override
    public void actualizar(float dt) {
        for (CinemaPaso paso : pasos) {
            if (!paso.terminado()) paso.actualizar(dt);
        }
    }

    @Override
    public boolean terminado() {
        for (CinemaPaso paso : pasos) {
            if (!paso.terminado()) return false;
        }
        return true;
    }

    @Override
    public void terminar() {
        for (CinemaPaso paso : pasos) paso.terminar();
    }
}