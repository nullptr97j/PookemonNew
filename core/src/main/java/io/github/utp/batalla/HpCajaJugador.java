package io.github.utp.batalla;

import com.badlogic.gdx.graphics.g2d.SpriteBatch;

import io.github.utp.Consts;
import io.github.utp.juego.JugadorSkin;
import io.github.utp.recursos.Fuente;
import io.github.utp.recursos.Sprites;

public class HpCajaJugador extends HpCaja {
    private AnimacionFlotar animacionFlotar;

    public HpCajaJugador(
        JugadorSkin jugadorSkin,
        Fuente fuenteMini
    ) {
        super(
            Sprites.JUGADOR_HP,
            fuenteMini,
            jugadorSkin,
            126,  76,
            14, 3,
            47, 17
        );
        animacionFlotar = new AnimacionFlotar(0.75f, 2);
        velocidad = 200.0f;
    }

    public void ocultar() {
        x = Consts.ANCHO+textura.getAncho();
    }

    public void setAnimacionFlotar(AnimacionFlotar animacion) {
        this.animacionFlotar = animacion;
    }

    public AnimacionFlotar getAnimacionFlotar() {
        return animacionFlotar;
    }

    @Override 
    public void actualizar(float dt) {
        super.actualizar(dt);
        if (animacionFlotar != null) animacionFlotar.actualizar(dt);
    }

    @Override
    public void dibujar(SpriteBatch batch) {
        // Guardar posicion original
        float yOriginal = y;
        
        // Aplicar offset cuantizado solo si la animación está activa
        if (animacionFlotar != null && animacionFlotar.estaActiva()) {
            y -= animacionFlotar.getOffsetY();
        }
        
        super.dibujar(batch);
        
        fuente.dibujarTexto(
            batch,
            (int)getHpAnimado() + "/" + pokemon.getHpMaximo(),
            (int)(x + 64),
            (int)(y + 21),
            Consts.HP_ESTILO
        );
        
        // Restaurar posición
        y = yOriginal;
    }
}