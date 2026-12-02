package io.github.utp.sistemas;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.TextureRegion;

import io.github.utp.Consts;
import io.github.utp.recursos.Sprites;

public class Textura {
    private TextureRegion region;
    
    // 8 direcciones posibles (45° cada una)
    private static final int DIRECCIONES = 8;
    private static final float ANGULO_POR_DIRECCION = 360.0f / DIRECCIONES;

    public Textura(
        Texture atlas,
        int x, int y, int w, int h
    ) {
        region = new TextureRegion(atlas, x, y, w, h);
    }

    public Textura(TextureRegion region) {
        this.region = region;
    }

    public Textura cortar(int x, int y, int w, int h) {
        TextureRegion pieza = new TextureRegion(
            region,
            x, y, w, h
        );
        return new Textura(pieza);
    }

    public TextureRegion getTextureRegion() {
        return region;
    }

    public int getAncho() {
        return region.getRegionWidth();
    }

    public int getAlto() {
        return region.getRegionHeight();
    }

    public void voltear(boolean x, boolean y) {
        region.flip(x, y);
    }

    public void desvoltear() {
        region.flip(region.isFlipX(), region.isFlipY());
    }

    public static float cuantizarAngulo(float angulo) {
        // Normalizar a 0-360
        angulo = angulo % 360;
        if (angulo < 0) angulo += 360;
        
        // Redondear a la dirección más cercana
        int direccion = Math.round(angulo / ANGULO_POR_DIRECCION);
        direccion = direccion % DIRECCIONES;
        
        return direccion * ANGULO_POR_DIRECCION;
    }

    public void dibujar(
        SpriteBatch batch,
        int x, int y
    ) {
        voltear(false, true);
        batch.draw(
            region,
            (float)x, (float)y
        );
        desvoltear();
    }

    public static void dibujarRect(
        SpriteBatch batch,
        int x, int y,
        int w, int h,
        Color color
    ) {
        batch.setColor(color);
        Sprites.PIXEL_BLANCO.dibujar(
            batch,
            x, y,
            w, h,
            false,
            false
        );
        batch.setColor(Color.WHITE);
    }

    private static void dibujarFranja(
        SpriteBatch batch,
        Textura[] tiles,
        int index,
        int posX,
        int posY,
        int anchoTiles
    ) {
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

    public static void dibujarCaja(
        SpriteBatch batch,
        Textura[] tiles,
        int x, int y,
        int ancho, int alto
    ) {
        int anchoTiles = ancho / Consts.TILE_TAMANO;
        int altoTiles  = alto / Consts.TILE_TAMANO;

        if (anchoTiles < 2 || altoTiles < 2) return;

        int posY = y;
        dibujarFranja(
            batch,
            tiles,
            0,
            x, posY,
            anchoTiles
        );
        posY += Consts.TILE_TAMANO;

        for (int i = 0; i < altoTiles-2; i++) {
            dibujarFranja(batch, tiles, 3, x, posY, anchoTiles);
            posY += Consts.TILE_TAMANO;
        }

        dibujarFranja(
            batch,
            tiles,
            6,
            x, posY,
            anchoTiles
        );
    }

    public Color getColorPixel(int x, int y) {
        int globalX = region.getRegionX() + x;
        int globalY = region.getRegionY() + y;

        int colorPixel = Sprites.pixmaps[0].getPixel(globalX, globalY);

        Color color = new Color();
        Color.rgba8888ToColor(color, colorPixel);
        return color;
    }

    public void dibujar(
        SpriteBatch batch,
        int x, int y,
        float rotacion,
        int escalaX, int escalaY,
        boolean voltearX,
        boolean voltearY
    ) {
        int texAncho = getAncho();
        int texAlto = getAlto();
        
        // Cuantizar el ángulo a la direccion mas cercana
        float anguloCuantizado = cuantizarAngulo(rotacion);

        voltear(voltearX, !voltearY);

        // Dibujar con rotación alrededor del centro del sprite
        batch.draw(
            region,
            (float)x, (float)y,
            (float)(texAncho * escalaX) / 2,
            (float)(texAlto * escalaY) / 2,
            (float)(texAncho * escalaX),
            (float)(texAlto * escalaY),
            1, 1,
            anguloCuantizado
        );
        
        desvoltear();
    }

    public void dibujar(
        SpriteBatch batch,
        int x, int y,
        int escalaX, int escalaY,
        boolean voltearX,
        boolean voltearY
    ) {
        int texAncho = getAncho();
        int texAlto = getAlto();

        voltear(voltearX, !voltearY);

        batch.draw(
            region,
            (float)x, (float)y,
            (float)(texAncho*escalaX),
            (float)(texAlto*escalaY)
        );
        desvoltear();
    }
}