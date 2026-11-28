package io.github.utp.escenas;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;

import io.github.utp.Consts;
import io.github.utp.entidad.Jugador;
import io.github.utp.juego.Escena;
import io.github.utp.juego.Juego;
import io.github.utp.recursos.Audio;
import io.github.utp.recursos.Fuente;
import io.github.utp.recursos.Sprites;
import io.github.utp.ui.MenuHorizontal;
import io.github.utp.ui.elementos.CajaSkin;

public class SeleccionMenu extends Escena {
    private Juego juego;

    public SeleccionMenu(Juego juego) {
        this.juego = juego;
        MenuHorizontal menu = new MenuHorizontal(
            8, 32,
            Consts.ANCHO-16, 96
        );

        menu.agregarElemento(
            new CajaSkin(
                juego,
                Jugador.Genero.Hombre
            )
        );
        menu.agregarElemento(
            new CajaSkin(
                juego,
                Jugador.Genero.Mujer
            )
        );

        juego.getUi().limpiarMenus();
        juego.getUi().agregarMenu(menu);

        Audio.MENU_MUS.reproducir();
    }

    @Override
    public void dibujar(SpriteBatch batch) {
        super.dibujar(batch);
        juego.getUi().dibujar(batch);
        String texto = "Elije tu personaje";

        Fuente fuente = juego.getFuente();
        fuente.dibujarTexto(
            batch,
            texto,
            (Consts.ANCHO-fuente.calcularAnchoTexto(texto))/2,
            8
        );
    }

    @Override
    public void mostrar() {
        setFondo(Sprites.FONDO_MENU);
    }
}
