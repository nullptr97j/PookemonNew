package io.github.utp.ui.elementos;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;

import io.github.utp.Consts;
import io.github.utp.recursos.Sprites;
import io.github.utp.sistemas.Textura;
import io.github.utp.ui.Elemento;

public class Caja extends Elemento {
    private Textura tiles[] = Sprites.CAJA_FRAMES;
    
    private void dibujarFranja(
        SpriteBatch batch,
        int index,
        int posY,
        int anchoTiles
    ) {
        int posX = x;
        tiles[index].dibujar(
            batch,
            posX, posY
        );
        posX += Consts.TILE_TAMANO;

        for (int x = 0; x < anchoTiles-2; x++) {
            tiles[index+1].dibujar(
                batch,
                posX, posY
            );
            posX += Consts.TILE_TAMANO;
        }

        tiles[index+2].dibujar(
            batch,
            posX, posY
        );       
    }

    @Override 
    public void dibujar(SpriteBatch batch) {
        int anchoTiles = ancho / Consts.TILE_TAMANO;
        int altoTiles  = alto / Consts.TILE_TAMANO;

        if (anchoTiles < 2 || altoTiles < 2) return;

        if (seleccionado) {
            batch.setColor(new Color(0x7371adFF));
        }
        int posY = y;
        dibujarFranja(
            batch,
            0, posY,
            anchoTiles
        );
        posY += Consts.TILE_TAMANO;

        for (int y = 0; y < altoTiles-2; y++) {
            dibujarFranja(batch, 3, posY, anchoTiles);
            posY += Consts.TILE_TAMANO;
        }

        dibujarFranja(
            batch,
            6, posY,
            anchoTiles
        );

        batch.setColor(Color.WHITE);
    }
}
