package io.github.utp.escenas;
import java.util.Iterator;

import com.badlogic.gdx.graphics.g2d.SpriteBatch;

import io.github.utp.Consts;
import io.github.utp.entidad.Jugador;
import io.github.utp.juego.Entrada;
import io.github.utp.juego.Escena;
import io.github.utp.juego.pokemon.Pokemon;
import io.github.utp.juego.registros.Registro;
import io.github.utp.recursos.Audio;
import io.github.utp.recursos.Fuente;
import io.github.utp.recursos.Recursos;
import io.github.utp.recursos.Sprites;
import io.github.utp.sistemas.FabricaEscena;
import io.github.utp.sistemas.GestorEscenas;
import io.github.utp.sistemas.ObservadorConfirmar;
import io.github.utp.sistemas.ObservadorElemento;
import io.github.utp.sistemas.ObservadorMenu;
import io.github.utp.ui.MenuHorizontal;
import io.github.utp.ui.Ui;
import io.github.utp.ui.elementos.CajaPokemon;
import io.github.utp.ui.elementos.CajaSkin;

public class SeleccionMenu extends Escena {
    public enum SubMenu {
        Personaje,
        Pokemon
    }

    public static final FabricaEscena FABRICA = (juego, gestor) -> 
        new SeleccionMenu(
            juego.getUi(),
            Recursos.getInstancia().getFuente(),
            gestor,
            juego.getEntrada(),
            juego.getRegistros().getRegistroPokemon()
        );

    private Ui ui;
    private Fuente fuente;
    private SubMenu submenu = SubMenu.Personaje;
    private Entrada entrada;
    private GestorEscenas gestorEscenas;
    private Registro<Pokemon> registroPokemon;

    public SeleccionMenu(
        Ui ui,
        Fuente fuente,
        GestorEscenas gestorEscenas,
        Entrada entrada,
        Registro<Pokemon> registroPokemon
    ) {
        this.fuente = fuente;
        this.gestorEscenas = gestorEscenas;
        this.registroPokemon = registroPokemon;

        MenuHorizontal menu = new MenuHorizontal(
            8, 32,
            Consts.ANCHO-16, 96
        );

        ObservadorElemento observador = new ObservadorConfirmar((elemento) -> abrirMenuPokemon());

        menu.setId(submenu.ordinal());
        menu.agregarElemento(
            new CajaSkin(
                Jugador.Genero.Hombre
            )
            .agregarObservador(observador)
        );
        menu.agregarElemento(
            new CajaSkin(
                Jugador.Genero.Mujer
            )
            .agregarObservador(observador)
        );

        ui.limpiarMenus();
        ui.agregarMenu(menu);

        this.ui = ui;
        this.entrada = entrada;
        Audio.MENU_MUS.reproducir(true);

        ObservadorMenu observadorMenu = (menuAbiertoId, _menuCerradoId) -> {
            submenu = SubMenu.values()[menuAbiertoId];
        };
        ui.agregarObservador(observadorMenu);
    }

    public void abrirMenuPokemon() {
        submenu = SubMenu.Pokemon;

        MenuHorizontal menu = new MenuHorizontal(
            8, 32,
            Consts.ANCHO-16, 96
        );
        menu.setId(submenu.ordinal());

        ObservadorElemento observador = new ObservadorConfirmar((elemento) -> {
            CajaPokemon cajaPokemon = (CajaPokemon)elemento;
            Recursos.getInstancia().elegirPokemon(cajaPokemon.getPokemon(), registroPokemon);
        });
        Iterator<Pokemon> iteratorPokemon = registroPokemon.iterator();
        while (iteratorPokemon.hasNext()) {
            Pokemon pokemon = iteratorPokemon.next();

            menu.agregarElemento(
                new CajaPokemon(
                    pokemon,
                    gestorEscenas
                )
                .agregarObservador(observador)
            );
        }

        ui.agregarMenu(menu);
    }

    @Override
    public void actualizar(float dt) {
        ui.actualizar(dt, entrada);
    }

    @Override
    public void dibujar(SpriteBatch batch) {
        super.dibujar(batch);
        ui.dibujar(batch);

        String texto = "PlaceHolder";
        if (submenu == SubMenu.Personaje) {
            texto = "Elige tu personaje";
        }
        else if (submenu == SubMenu.Pokemon) {
            texto = "Elige tu Pokémon";
        }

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
