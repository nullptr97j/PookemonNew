package io.github.utp.recursos;

import java.util.HashMap;
import java.util.PrimitiveIterator.OfInt;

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

    public static class Estilo {
        public Color textoColor;
        public Color textoBordeColor;
        public int espacioX;

        public Estilo(Color textoColor, Color textoBordeColor) {
            this.textoColor = textoColor;
            this.textoBordeColor = textoBordeColor;
            this.espacioX = 1;
        }

        public Estilo(Color textoColor, Color textoBordeColor, int espacioX) {
            this.textoColor = textoColor;
            this.textoBordeColor = textoBordeColor;
            this.espacioX = espacioX;
        }
    }

    private HashMap<Integer, CaracterSprite> caracteres = new HashMap<>();
    private int lineaEspacio;

    public static final Estilo ESTILO_DEFECTO = new Estilo(Color.WHITE.cpy(), Color.DARK_GRAY.cpy(), 1);

    public static String PKM_SYMBOLO = "\u001F";
    public static String NIVEL_SYMBOLO = getEmoji("🆙");
    public static String PODER_SYMBOLO = getEmoji("⚡");

    public static String MACHO_SYMBOLO = getEmoji("♂️");
    public static String HEMBRA_SYMBOLO = getEmoji("♀️");

    private static String getEmoji(String emoji) {
        return new String(Character.toChars(emoji.codePointAt(0)));
    }

    public Fuente(
        Textura textura,
        String caracteres
    ) {
        int x = 0;
        int alto = textura.getAlto() / 2;
        lineaEspacio = alto + 1;

        OfInt iterator = caracteres.codePoints().iterator();
        while (iterator.hasNext()) {
            int code = iterator.nextInt();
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
                code,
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
            (int)31,
            new CaracterSprite(
                pkmTexto.cortar(0, 0, pkmTextoAncho, pkmTextoAltoMitad),
                pkmTexto.cortar(0, pkmTextoAltoMitad, pkmTextoAncho, pkmTextoAltoMitad)
            )
        );
    }

    public int calcularAnchoTexto(String texto) {
        int ancho = 0;

        OfInt iterator = texto.codePoints().iterator();
        while (iterator.hasNext()) {
            int code = iterator.nextInt();
            CaracterSprite sprite = this.caracteres.get(code);
            if (sprite != null) {
                ancho += sprite.caracter.getAncho() + ESTILO_DEFECTO.espacioX;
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
            ESTILO_DEFECTO
        );
    }

    public Vector2 dibujarTexto(
        SpriteBatch batch,
        String texto,
        int x, int y,
        Estilo estilo
    ) {
        int xOriginal = x;
        OfInt iterator = texto.codePoints().iterator();
        while (iterator.hasNext()) {
            int code = iterator.nextInt();
            if (code == '\n') {
                x = xOriginal;
                y += lineaEspacio;
                continue;
            }
            
            CaracterSprite sprite = this.caracteres.get(code);
            if (sprite != null) {
                batch.setColor(estilo.textoBordeColor);
                sprite.borde.dibujar(batch, x, y);

                batch.setColor(estilo.textoColor);
                sprite.caracter.dibujar(batch, x, y);
                x += sprite.caracter.getAncho() + estilo.espacioX;
            }
        }

        batch.setColor(Color.WHITE);
        return new Vector2(x, y);
    }
}