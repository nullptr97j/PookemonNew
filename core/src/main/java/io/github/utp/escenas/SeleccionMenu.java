package io.github.utp.escenas;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;

import io.github.utp.Consts;
import io.github.utp.entidad.Jugador;
import io.github.utp.juego.Escena;
import io.github.utp.recursos.Audio;
import io.github.utp.recursos.Fuente;
import io.github.utp.recursos.Recursos;
import io.github.utp.recursos.Sprites;
import io.github.utp.sistemas.FabricaEscena;
import io.github.utp.sistemas.GestorEscenas;
import io.github.utp.ui.MenuHorizontal;
import io.github.utp.ui.Ui;
import io.github.utp.ui.elementos.CajaSkin;

public class SeleccionMenu extends Escena {
    public static final FabricaEscena FABRICA = (juego, gestor) -> 
        new SeleccionMenu(juego.getUi(), Recursos.getInstancia().getFuente(), gestor);

    private Ui ui;
    private Fuente fuente;

    public SeleccionMenu(
        Ui ui,
        Fuente fuente,
        GestorEscenas gestorEscenas
    ) {
        this.fuente = fuente;
        MenuHorizontal menu = new MenuHorizontal(
            8, 32,
            Consts.ANCHO-16, 96
        );

        menu.agregarElemento(
            new CajaSkin(
                Jugador.Genero.Hombre,
                gestorEscenas
            )
        );
        menu.agregarElemento(
            new CajaSkin(
                Jugador.Genero.Mujer,
                gestorEscenas
            )
        );

        ui.limpiarMenus();
        ui.agregarMenu(menu);

        this.ui = ui;
        Audio.MENU_MUS.reproducir(true);
    }

    @Override
    public void dibujar(SpriteBatch batch) {
        super.dibujar(batch);
        ui.dibujar(batch);
        String texto = "Elije tu personaje";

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
