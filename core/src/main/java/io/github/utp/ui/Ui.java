package io.github.utp.ui;

import java.util.ArrayList;
import java.util.List;

import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import io.github.utp.juego.Entrada;
import io.github.utp.juego.Entrada.Boton;
import io.github.utp.recursos.Audio;
import io.github.utp.sistemas.Direccion;
import io.github.utp.sistemas.ObservadorMenu;

public class Ui {
    protected ArrayList<Menu> menus = new ArrayList<>();
    protected boolean activado = true;

    private List<ObservadorMenu> observadores = new ArrayList<>();

    public void limpiarMenus() {
        menus.clear();
    }

    public void agregarMenu(Menu menu) {
        menus.add(menu);
    }

    public void limpiarObservadores() {
        observadores.clear();
    }

    public void agregarObservador(ObservadorMenu observador) {
        observadores.add(observador);
    }

    public void removerObservador(ObservadorMenu observador) {
        observadores.remove(observador);
    }

    public void regresar() {
        if (menus.size() > 1) {
            int menuCerradoId = menus.remove(menus.size() - 1).getId();
            int menuAbiertoId = Menu.NO_ID;

            Menu menuActivo = getMenuActivo();
            if (menuActivo != null) menuAbiertoId = menuActivo.getId();
            Audio.CLICK_SFX.reproducir();

            for (ObservadorMenu observador : observadores) {
                observador.onMenuCerrado(
                    menuAbiertoId,
                    menuCerradoId
                );
            }
        }
    }

    private Menu getMenuActivo() {
        if (menus.isEmpty()) return null;
        return menus.get(menus.size() - 1); // El ultimo es el activo
    }

    private void mandarDireccion(Menu menu, Direccion direccion) {
        Audio.CLICK_SFX.reproducir();
        menu.mover(direccion);
    }

    private void mandarIngreso(Boton boton) {
        Menu menuActivo = getMenuActivo();
        if (menuActivo == null) return;
        if (menuActivo.estaOcupado())
            return;
        
        switch (boton) {
            case Up:
                mandarDireccion(menuActivo, Direccion.ARRIBA);
                break;
            case Down:
                mandarDireccion(menuActivo, Direccion.ABAJO);
                break;
            case Left:
                mandarDireccion(menuActivo, Direccion.IZQUIERDA);
                break;
            case Right:
                mandarDireccion(menuActivo, Direccion.DERECHA);
                break;
            case A:
                if (menuActivo.confirmar()) {
                    Audio.CLICK_SFX.reproducir();
                }
                break;
            case B:
                regresar();
                break;
            default:
                break;
        }
    }

    public void activar() {
        this.activado = true;
    }

    public void desactivar() {
        this.activado = false;
    }

    public boolean isActivado() {
        return activado;
    }

    public void actualizar(float dt, Entrada entrada) {
        if (!activado) return;
        for (Boton boton : Boton.values()) {
            if (entrada.botonPresionado(boton)) {
                mandarIngreso(boton);
            }
        }
        // Actualizar todos los menus (por si tienen animaciones)
        for (Menu menu : menus) {
            menu.actualizar(dt);
        }
    }

    public void dibujar(SpriteBatch batch) {
        Menu menuActivo = getMenuActivo();

        if (menuActivo != null) menuActivo.dibujar(batch);
    }
}