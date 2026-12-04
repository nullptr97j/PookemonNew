package io.github.utp.entidad;

import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import io.github.utp.sistemas.Textura;
import io.github.utp.sistemas.cinematica.MoverPaso;

public class Entidad {
    public float x = 0.0f, y = 0.0f;
    public int escalaX = 1, escalaY = 1;
    public boolean voltearX = false, voltearY = false;
    public boolean visible = true;
    public Textura textura;

    public Entidad(Entidad entidad) {
        x = entidad.x; y = entidad.y;
        escalaX = entidad.escalaX;
        escalaY = entidad.escalaY;
        voltearX = entidad.voltearX;
        voltearY = entidad.voltearY;
        textura = entidad.textura;
        visible = entidad.visible;
    }

    public Entidad(EntidadBuilder builder, Textura textura) {
        this.x = builder.x; this.y = builder.y;
        this.escalaX = builder.escalaX;
        this.escalaY = builder.escalaY;
        this.voltearX = builder.voltearX;
        this.voltearY = builder.voltearY;
        this.visible = builder.visible;
        this.textura = textura;
    }

    public void actualizar(float dt) {}

    /*
        draw(
            TextureRegion region,
            float x, float y,
            float originX,
            float originY,
            float width,
            float height,
            float scaleX,
            float scaleY,
            float rotation
        )
    */
    public void dibujar(SpriteBatch batch) {
        if (!visible || textura == null) return;

        textura.dibujar(
            batch,
            (int)x, (int)y,
            escalaX, escalaY,
            voltearX, voltearY
        );
    }

    public MoverPaso moverX(float destinoX, float velocidad) {
        return new MoverPaso(
            x, destinoX,
            velocidad,
            x -> this.x = x
        );
    }
}