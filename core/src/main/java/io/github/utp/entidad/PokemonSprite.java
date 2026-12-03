package io.github.utp.entidad;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;

import io.github.utp.batalla.AnimacionFlotar;
import io.github.utp.juego.pokemon.Pokemon;
import io.github.utp.sistemas.cinematica.Cinematica;
import io.github.utp.sistemas.cinematica.MoverPaso;

public class PokemonSprite extends SpriteAnimado {
    private Pokemon tipo;
    private boolean esOponente;
    private Color color = new Color();
    private AnimacionFlotar animacionFlotar;

    public PokemonSprite(
        Pokemon tipo,
        boolean esOponente
    ) {
        super(
            new EntidadBuilder(),
            tipo.getAnimacionesFrente()
        );
        this.tipo = tipo;
        this.esOponente = esOponente;
        visible = false;
        color.set(Color.WHITE);
        animacionFlotar = new AnimacionFlotar(1.0f, 2);
    }

    public Pokemon getPokemon() {
        return tipo;
    }

    public String getNombre() {
        return tipo.getNombre();
    }

    public void setAnimacionFlotar(AnimacionFlotar animacion) {
        this.animacionFlotar = animacion;
    }

    public AnimacionFlotar getAnimacionFlotar() {
        return animacionFlotar;
    }

    public void mostrar(float x, float y) {
        if (esOponente) {
            reproducir(Pokemon.ANIM_INTRO);
        }
        this.x = x - textura.getAncho() / 4;
        this.y = y + 4;
        tipo.getGrito().reproducir();
        visible = true;
    }

    public void setOpacidad(float opacidad) {
        color.a = opacidad;
    }

    public void setAura(float opacidad) {
        color.set(Color.PURPLE);
        color.a = opacidad;
    }

    public void setColor(Color color) {
        this.color.set(color);
    }

    public Color getColor() {
        return color;
    }

    public void agregarAnimacionMorir(
        Cinematica cinematica
    ) {
        float destinoY = y + textura.getAlto();
        cinematica.add(new MoverPaso(
            y, destinoY,
            110.0f,
            (y) -> this.y = y
        ));
    }

    @Override 
    public void actualizar(float dt) {
        super.actualizar(dt);
        if (animacionFlotar != null) animacionFlotar.actualizar(dt);
    }

    @Override
    public void dibujar(SpriteBatch batch) {
        batch.setColor(color); 
        // Guardar posición original
        float yOriginal = y;
        
        if (!esOponente) {
            // Aplicar offset cuantizado solo si es el jugador Y la animacion esta activa
            if (animacionFlotar != null && animacionFlotar.estaActiva()) {
                y += animacionFlotar.getOffsetY();
            }

            textura = tipo.getSpriteDetras();
        }
        super.dibujar(batch);
        
        // Restaurar posicion
        y = yOriginal;
        batch.setColor(Color.WHITE);
    }
}