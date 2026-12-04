package io.github.utp.sistemas.cinematica;

import java.util.function.Supplier;

public class TardePaso implements CinemaPaso {
    private Supplier<CinemaPaso> pasoSupplier;
    private CinemaPaso paso = null;

    public TardePaso(Supplier<CinemaPaso> pasoSupplier) {
        this.pasoSupplier = pasoSupplier;
    }

    public void comenzar() {
        paso = pasoSupplier.get();
        paso.comenzar();
    }

    public void actualizar(float dt) {
        paso.actualizar(dt);
    }

    public boolean terminado() {
        return paso.terminado();
    }

    public void terminar() {
        paso.terminar();
    }
}
