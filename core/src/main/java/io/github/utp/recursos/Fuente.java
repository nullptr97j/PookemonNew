package io.github.utp.recursos;

import java.util.HashMap;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;

import io.github.utp.sistemas.Textura;

public class Fuente {
    private HashMap<Character, Textura> caracteres = new HashMap<>();
    private int lineaEspacio;

    public Fuente(
        Textura textura,
        String caracteres
    ) {
        int x = 0;
        int alto = textura.getAlto();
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
            int ancho = x - antesX;
            this.caracteres.put(
                c,
                textura.cortar(antesX, 0, ancho - 1, alto)
            );
        }
    }

    public int calcularAnchoTexto(String texto) {
        int ancho = 0;
        for (int i = 0; i < texto.length(); i++) {
            char c = texto.charAt(i);

            Textura caracterTextura = this.caracteres.get(c);
            if (caracterTextura != null) {
                ancho += caracterTextura.getAncho();
            }
        }
        return ancho;
    }

    public void dibujarTexto(
        SpriteBatch batch,
        String texto,
        int x, int y
    ) {
        int xOriginal = x;
        for (int i = 0; i < texto.length(); i++) {
            char c = texto.charAt(i);
            if (c == '\n') {
                x = xOriginal;
                y += lineaEspacio;
                continue;
            }

            Textura caracterTextura = this.caracteres.get(c);
            if (caracterTextura != null) {
                caracterTextura.dibujar(batch, x, y);
                x += caracterTextura.getAncho();
            }
        }
    }
}
