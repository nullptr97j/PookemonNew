package io.github.utp.sistemas;

import com.badlogic.gdx.graphics.g2d.SpriteBatch;

import io.github.utp.Consts;
import io.github.utp.Main;
import io.github.utp.juego.Juego;
import io.github.utp.juego.Entrada.Boton;
import io.github.utp.sistemas.transiciones.Transicion;
import io.github.utp.ui.Ui;

public class GestorEscenas {
    private Main main;
    private Juego juego;
    
    // Estado de transicion
    private Transicion transicionActiva = null;
    private FabricaEscena fabricaPendiente = null;
    private boolean puntoMedioEjecutado = false;

    public GestorEscenas(Main main, Juego juego) {
        this.main = main;
        this.juego = juego;
    }

    public void cambiarA(FabricaEscena fabrica) {
        Ui ui = juego.getUi();
        ui.limpiarMenus();
        ui.limpiarObservadores();
        ui.activar();

        juego.getCinematica().resetear();
        main.setScreen(fabrica.construir(juego, this));
    }

    // Cambio con transicion
    public void cambiarConTransicion(FabricaEscena fabrica, Transicion transicion) {
        juego.getUi().desactivar();
        this.fabricaPendiente = fabrica;
        this.transicionActiva = transicion;
        this.puntoMedioEjecutado = false;
        transicion.comenzar();
    }

    public void actualizar(float dt) {
        if (transicionActiva == null) return;

        if (Consts.DEBUG_MODE && juego.getEntrada().botonPresionado(Boton.Start)) {
            transicionActiva.terminar();
            juego.getCinematica().forzarTerminar();
        }

        transicionActiva.actualizar(dt);

        // En el punto medio, cambiar la pantalla
        if (transicionActiva.puntoMedioAlcanzado() && !puntoMedioEjecutado) {
            puntoMedioEjecutado = true;
            cambiarA(fabricaPendiente);
        }

        // Cuando termine, limpiar
        if (transicionActiva.terminada()) {
            transicionActiva = null;
            fabricaPendiente = null;
        }
    }

    public void dibujar(SpriteBatch batch) {
        if (transicionActiva != null) {
            transicionActiva.dibujar(batch);
        }
    }

    public boolean hayTransicionActiva() {
        return transicionActiva != null;
    }
}