package io.github.utp.sistemas.transiciones;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import io.github.utp.Consts;
import io.github.utp.sistemas.Textura;

public class TransicionFade implements Transicion {
    private enum Estado { ENTRANDO, SALIENDO, TERMINADA }
    private Estado estado = Estado.TERMINADA;
    
    private float duracion;
    private float tiempoActual = 0;
    private float opacidad = 0;
    private boolean puntoMedio = false;
    
    private static final int NIVELES_OPACIDAD = 6;
    private static final float PASO_OPACIDAD = 1.0f / (NIVELES_OPACIDAD - 1);

    public TransicionFade() {
        this.duracion = 0.5f;
    }

    public TransicionFade(float duracion) {
        this.duracion = duracion;
    }

    @Override
    public void comenzar() {
        estado = Estado.ENTRANDO;
        tiempoActual = 0;
        opacidad = 0;
        puntoMedio = false;
    }

    @Override
    public void actualizar(float dt) {
        if (estado == Estado.TERMINADA) return;

        tiempoActual += dt;
        
        if (estado == Estado.ENTRANDO) {
            // Calcular progreso continuo
            float progreso = Math.min(1.0f, tiempoActual / duracion);
            
            // Redondeamos al nivel mas cercano
            int nivel = Math.round(progreso * (NIVELES_OPACIDAD - 1));
            opacidad = nivel * PASO_OPACIDAD;
            
            if (tiempoActual >= duracion) {
                opacidad = 1.0f; 
                puntoMedio = true;
                estado = Estado.SALIENDO;
                tiempoActual = 0;
            }
        } 
        else if (estado == Estado.SALIENDO) {
            // Progreso inverso para el fade out
            float progreso = Math.min(1.0f, tiempoActual / duracion);
            
            // Cuantizar tambien en la salida
            int nivel = Math.round((1.0f - progreso) * (NIVELES_OPACIDAD - 1));
            opacidad = nivel * PASO_OPACIDAD;
            
            if (tiempoActual >= duracion) {
                opacidad = 0.0f;
                estado = Estado.TERMINADA;
            }
        }
    }

    @Override
    public void dibujar(SpriteBatch batch) {
        if (estado == Estado.TERMINADA || opacidad <= 0) return;

        Color color = new Color(0.0f, 0.0f, 0.0f, opacidad);
        Textura.dibujarRect(
            batch,
            0, 0,
            Consts.ANCHO,
            Consts.ALTO,
            color
        );
    }

    @Override
    public boolean terminada() {
        return estado == Estado.TERMINADA;
    }

    @Override
    public boolean puntoMedioAlcanzado() {
        return puntoMedio;
    }

    @Override
    public void terminar() {
        estado = Estado.TERMINADA;
        puntoMedio = true;
    }
}