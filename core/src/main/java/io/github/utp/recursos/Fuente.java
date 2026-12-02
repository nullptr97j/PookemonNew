package io.github.utp.recursos;

import java.util.HashMap;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.math.Vector2;

import io.github.utp.sistemas.Textura;

public class Fuente {
    class CaracterSprite {
        Textura caracter;
        Textura borde;

        public CaracterSprite(Textura caracter, Textura borde) {
            this.caracter = caracter;
            this.borde = borde;
        }
    }

    private HashMap<Character, CaracterSprite> caracteres = new HashMap<>();
    private int espacioX = 1;
    private int lineaEspacio;

    public static final Color COLOR = Color.WHITE;
    public static final Color COLOR_BORDE = Color.DARK_GRAY;

    public static String PKM_SYMBOLO = "\u001F";

    public Fuente(
        Textura textura,
        String caracteres
    ) {
        int x = 0;
        int alto = textura.getAlto() / 2;
        lineaEspacio = alto + 1;

        for (int i = 0; i < caracteres.length(); i++) {
            char c = caracteres.charAt(i);

            int antesX = x;

            do {
                x++;
                if (x > textura.getAncho()) {
                    return;
                }
            } while (textura.getColorPixel(x, 0).equals(Color.RED) != true);

            x++;
            int ancho = x - antesX - 1;
            this.caracteres.put(
                c,
                new CaracterSprite(
                    textura.cortar(antesX, 0, ancho, alto),
                    textura.cortar(antesX, alto, ancho, alto)
                )
            );
        }

        Textura pkmTexto = Sprites.PKM_TEXTO;
        int pkmTextoAncho = pkmTexto.getAncho();
        int pkmTextoAltoMitad = pkmTexto.getAlto() / 2;
        this.caracteres.put(
            (char)31,
            new CaracterSprite(
                pkmTexto.cortar(0, 0, pkmTextoAncho, pkmTextoAltoMitad),
                pkmTexto.cortar(0, pkmTextoAltoMitad, pkmTextoAncho, pkmTextoAltoMitad)
            )
        );
    }

    public int calcularAnchoTexto(String texto) {
        int ancho = 0;
        for (int i = 0; i < texto.length(); i++) {
            char c = texto.charAt(i);

            CaracterSprite sprite = this.caracteres.get(c);
            if (sprite != null) {
                ancho += sprite.caracter.getAncho() + espacioX;
            }
        }
        return ancho;
    }

    public void dibujarTexto(
        SpriteBatch batch,
        String texto,
        int x, int y
    ) {
        dibujarTexto(
            batch,
            texto,
            x, y,
            COLOR,
            COLOR_BORDE,
            this.espacioX
        );
    }

    public Vector2 dibujarTexto(
        SpriteBatch batch,
        String texto,
        int x, int y,
        Color color,
        Color colorBorde,
        int espacioX
    ) {
        int xOriginal = x;
        for (int i = 0; i < texto.length(); i++) {
            char c = texto.charAt(i);
            if (c == '\n') {
                x = xOriginal;
                y += lineaEspacio;
                continue;
            }
            
            CaracterSprite sprite = this.caracteres.get(c);
            if (sprite != null) {
                batch.setColor(colorBorde);
                sprite.borde.dibujar(batch, x, y);

                batch.setColor(color);
                sprite.caracter.dibujar(batch, x, y);
                x += sprite.caracter.getAncho() + espacioX;
            }
        }

        batch.setColor(Color.WHITE);
        return new Vector2(x, y);
    }
}