package io.github.utp.sistemas;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.TextureRegion;

import io.github.utp.recursos.Sprites;

public class Textura {
    private TextureRegion region;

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
