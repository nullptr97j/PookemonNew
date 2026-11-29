package io.github.utp.escenas;

import io.github.utp.entidad.*;
import io.github.utp.juego.Entrada;
import io.github.utp.juego.Escena;
import io.github.utp.juego.JugadorSkin;
import io.github.utp.recursos.Audio;
import io.github.utp.recursos.Recursos;
import io.github.utp.recursos.Sprites;
import io.github.utp.sistemas.FabricaEscena;
import io.github.utp.sistemas.GestorEscenas;
import io.github.utp.sistemas.cinematica.Cinematica;
import io.github.utp.sistemas.cinematica.DialogoPaso;
import io.github.utp.sistemas.transiciones.TransicionBatalla;
import io.github.utp.ui.CajaDialogo;
import io.github.utp.ui.CajaDialogoBuilder;

public class Estadio extends Escena {

    public static final FabricaEscena FABRICA = (juego, gestor) -> 
        new Estadio(
            juego.getEntrada(),
            juego.getCinematica(),
            gestor
        );

    private Entrada entrada;
    private Cinematica cinematica;
    private GestorEscenas gestorEscenas;

    public Estadio(
        Entrada entrada,
        Cinematica cinematica,
        GestorEscenas gestorEscenas
    ) {
        this.entrada = entrada;
        this.cinematica = cinematica;
        this.gestorEscenas = gestorEscenas;
    }

    @Override
    public void mostrar() {
        setFondo(Sprites.ESTADIO);

        Recursos recursos = Recursos.getInstancia();
        JugadorSkin skinJugador = recursos.getSkinElegida();
        JugadorSkin skinOponente = recursos.getSkinOponente();

        Jugador jugador = new Jugador(
            entrada,
            cinematica,
            skinJugador
        );
        entidades.add(jugador);

        CajaDialogo cajaDialogo = new CajaDialogoBuilder()
            .construir(entrada);

        DialogoPaso pasoDialogo = new DialogoPaso();
    
        cajaDialogo.setOnCerrar(() -> {
            Audio.BATALLA_MUS.reproducir(true);
            gestorEscenas.cambiarConTransicion(Batalla.FABRICA, new TransicionBatalla());
            //pasoDialogo.marcarTerminado();
        });

        Oponente oponente = new Oponente(cinematica, skinOponente, jugador, pasoDialogo);
        oponente.setObservadorDialogo(cajaDialogo);

        entidades.add(oponente);
        entidades.add(cajaDialogo);
    }
}