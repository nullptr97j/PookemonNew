package io.github.utp.batalla;

import java.util.function.Consumer;
import java.util.function.IntConsumer;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;

import io.github.utp.Consts;
import io.github.utp.entidad.PokemonSprite;
import io.github.utp.juego.Entrada;
import io.github.utp.juego.pokemon.movimientos.Movimiento;
import io.github.utp.recursos.Fuente;
import io.github.utp.recursos.Sprites;
import io.github.utp.sistemas.ObservadorConfirmar;
import io.github.utp.sistemas.ObservadorDialogo;
import io.github.utp.sistemas.ObservadorElemento;
import io.github.utp.sistemas.ObservadorMenu;
import io.github.utp.sistemas.Textura;
import io.github.utp.ui.Elemento;
import io.github.utp.ui.Menu;
import io.github.utp.ui.MenuGrid;
import io.github.utp.ui.MenuHorizontal;
import io.github.utp.ui.Ui;
import io.github.utp.ui.elementos.ElementoTexto;

public class MenuBatalla {
    private Ui ui;
    private Fuente fuente;
    private Fuente fuenteMini;
    private PokemonSprite pokemonJugador;
    private Textura tiles[] = Sprites.CAJA_FRAMES;
    private Entrada entrada;
    private HpCaja hpOponente, hpJugador;

    private final int MENU_PRINCIPAL_X = 120;
    private final int MENU_PRINCIPAL_Y = 112;
    private final int MENU_PRINCIPAL_ANCHO = 120;
    private final int MENU_PRINCIPAL_ALTO = 48;

    private final int MENU_STATS_OFFSET = 40;

    private final int MENU_ATAQUE_X = 0;
    private final int MENU_ATAQUE_Y = 112;
    private final int MENU_ATAQUE_ANCHO = 160;
    private final int MENU_ATAQUE_ALTO = 48;

    public enum SubMenu {
        Ninguno,
        Principal,
        Ataque
    }

    private SubMenu submenu = SubMenu.Ninguno;
    private ObservadorDialogo observadorDialogo;
    private Movimiento movimientoActual;

    class ObservadorMovimiento implements ObservadorElemento {
        private Runnable onConfirmar;
        private IntConsumer onSeleccionado;

        public ObservadorMovimiento(Runnable onConfirmar, IntConsumer onSeleccionado) {
            this.onConfirmar = onConfirmar;
            this.onSeleccionado = onSeleccionado;
        }

        public void onConfirmar(Elemento elemento) {
            onConfirmar.run();;
        }

        public void onSeleccionado(Elemento elemento) {
            onSeleccionado.accept(elemento.getId());
        }
    }

    public MenuBatalla(
        Ui ui, Entrada entrada,
        ObservadorDialogo observadorDialogo,
        Fuente fuente,
        Fuente fuenteMini,
        HpCaja hpJugador, HpCaja hpOponente,
        PokemonSprite pokemon
    ) {
        this.ui = ui;
        this.fuente = fuente;
        this.fuenteMini = fuenteMini;
        this.pokemonJugador = pokemon;
        this.entrada = entrada;
        this.observadorDialogo = observadorDialogo;
        this.hpJugador = hpJugador;
        this.hpOponente = hpOponente;

        ui.limpiarObservadores();
        ObservadorMenu observadorMenu = (menuAbiertoId, _menuCerradoId) -> {
            submenu = SubMenu.values()[menuAbiertoId];
        };
        ui.agregarObservador(observadorMenu);
    }

    public void mostrarMenuPrincipal(Runnable onLuchar, Runnable onHuir) {
        ui.activar();
        ui.limpiarMenus();
        submenu = SubMenu.Principal;
        observadorDialogo.setTexto("¿Qué hará\n" + pokemonJugador.getNombre() + "?");

        Menu menuPrincipal = new MenuHorizontal(
            MENU_PRINCIPAL_X, MENU_PRINCIPAL_Y,
            MENU_PRINCIPAL_ANCHO, MENU_PRINCIPAL_ALTO
        );
        menuPrincipal.setId(submenu.ordinal());

        menuPrincipal.agregarElemento(
            new ElementoTexto("Luchar", fuente)
                .agregarObservador(new ObservadorConfirmar((el) -> onLuchar.run()))
        );
        menuPrincipal.agregarElemento(
            new ElementoTexto("Huir", fuente)
                .agregarObservador(new ObservadorConfirmar((el) -> onHuir.run()))
        );

        ui.agregarMenu(menuPrincipal);
    }

    public void mostrarMenuAtaques(Consumer<Movimiento> onAtaqueSeleccionado) {
        submenu = SubMenu.Ataque;
        Menu menuAtaques = new MenuGrid(
            MENU_ATAQUE_X, MENU_ATAQUE_Y,
            MENU_ATAQUE_ANCHO-16, MENU_ATAQUE_ALTO - 8,
            2
        );
        menuAtaques.setId(submenu.ordinal());

        Movimiento[] movimientos = pokemonJugador.getPokemon().getMovimientos();
        int id = 0;

        for (Movimiento movimiento : movimientos) {
            Elemento texto = new ElementoTexto(movimiento.getNombre(), fuente)
                    .agregarObservador(
                        new ObservadorMovimiento(
                            () -> onAtaqueSeleccionado.accept(movimiento),
                            (movimiento_id) -> movimientoActual = movimientos[movimiento_id]
                        )
                    );
            texto.setId(id);

            menuAtaques.agregarElemento(texto);
            id++;
        }

        ui.agregarMenu(menuAtaques);
    }

    public void actualizar(float dt) {
        ui.actualizar(dt, entrada);
    }

    public void ocultar() {
        ui.limpiarMenus();
        submenu = SubMenu.Ninguno;
    }

    public SubMenu getSubmenu() { return submenu; }

    public void dibujar(SpriteBatch batch) {
        if (submenu == SubMenu.Ninguno) return;

        int menu_principal_x = MENU_PRINCIPAL_X;
        int menu_principal_ancho = MENU_PRINCIPAL_ANCHO;
        if (submenu == SubMenu.Ataque) {
            Textura.dibujarRect(
                batch,
                0,
                MENU_PRINCIPAL_Y,
                Consts.ANCHO,
                MENU_PRINCIPAL_ALTO,
                new Color(0x4a4152ff)
            );
            Textura.dibujarCaja(
                batch, tiles,
                MENU_ATAQUE_X, MENU_ATAQUE_Y,
                MENU_ATAQUE_ANCHO, MENU_ATAQUE_ALTO
            );
            int offset = MENU_STATS_OFFSET;
            menu_principal_x += offset;
            menu_principal_ancho -= offset;
        }

        Textura.dibujarCaja(
            batch, tiles,
            menu_principal_x, MENU_PRINCIPAL_Y,
            menu_principal_ancho, MENU_PRINCIPAL_ALTO
        );

        if (submenu == SubMenu.Ataque && movimientoActual != null) {
            int pp_x = menu_principal_x + 7;
            int pp_y = MENU_PRINCIPAL_Y + 10;

            fuenteMini.dibujarTexto(
                batch,
                "PP",
                pp_x,
                pp_y,
                Consts.ELEMENTO_TEXTO_ESTILO
            );

            fuenteMini.dibujarTexto(
                batch,
                movimientoActual.getPp() + "/ " + movimientoActual.getPpMaximo(),
                pp_x+34,
                pp_y,
                Consts.ELEMENTO_TEXTO_ESTILO
            );

            fuenteMini.dibujarTexto(
                batch,
                "TIPO/" + movimientoActual.getTipo(),
                pp_x,
                pp_y + 18,
                Consts.ELEMENTO_TEXTO_ESTILO
            );
        }
        ui.dibujar(batch);
    }
}