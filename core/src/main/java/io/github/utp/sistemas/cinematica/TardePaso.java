package io.github.utp.sistemas.cinematica;

import java.util.function.Supplier;

public class TardePaso implements CinemaPaso {
    // pasoSupplier = nos va a dar el paso
    private Supplier<CinemaPaso> pasoSupplier;
    // 'paso' es el paso actual
    private CinemaPaso paso = null;

    // En el constructor, le pasamos es supplier
    public TardePaso(Supplier<CinemaPaso> pasoSupplier) {
        this.pasoSupplier = pasoSupplier;
    }

    // Al comenzar, el supplier nos da el paso, y lo guardamos
    // en 'paso' y lo comenzamos
    public void comenzar() {
        paso = pasoSupplier.get();
        paso.comenzar();
    }

    // estos metodos llaman directamente a los metodos internos del
    // 'paso'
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
