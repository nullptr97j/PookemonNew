package io.github.utp.sistemas.transiciones;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import io.github.utp.Consts;
import io.github.utp.recursos.Sprites;
import io.github.utp.sistemas.Textura;

public class TransicionBatalla implements Transicion {
    private enum Estado {
        FLASH, BARRAS, PAUSA, SALIENDO, TERMINADA
    }

    private Estado estado = Estado.TERMINADA;

    private static final int NUM_FLASHES = 3;
    private static final int NIVELES_GRIS = 4; // 4 tonos de gris por flash
    private static final float TIEMPO_NIVEL = 0.025f; // Tiempo en cada nivel de gris
    private static final float[] GRIS_NIVELES = { 0.25f, 0.5f, 0.75f, 1.0f };

    private int flashActual = 0;
    private int nivelGrisActual = 0;
    private boolean subiendo = true; // true = subiendo tonos, false = bajando
    private float tiempoNivel = 0;
    private float opacidadFlash = 0;

    private static final int NUM_BARRAS = 5;
    private static final float ALTO_BARRA = 32.0f;
    private static final float VELOCIDAD_BARRA = 420.0f;
    private static final float OFFSET_ENTRE_BARRAS = 0.25f;

    private static final float TIEMPO_ROTACION = 0.05f; // Tiempo entre cada "salto" de ángulo
    private static final float ANGULO_POR_SALTO = 45.0f; // 8 saltos = rotación completa

    private static final float PROGRESO_MAXIMO = 1.0f + (32.0f / Consts.ANCHO);

    private float[] progresoBarras = new float[NUM_BARRAS];
    private float[] rotacionPokebolas = new float[NUM_BARRAS];
    private float[] timerRotacion = new float[NUM_BARRAS];
    private boolean[] direccionBarras = new boolean[NUM_BARRAS];
    private float tiempoBarras = 0;
    private boolean barrasCompletadas = false;

    private static final float DURACION_PAUSA = 0.25f; // Tiempo con pantalla negra
    private float tiempoPausa = 0;

    private static final float DURACION_SALIDA = 0.25f;
    private float tiempoSalida = 0;
    private float opacidadSalida = 1.0f;

    private boolean puntoMedio = false;

    public TransicionBatalla() {
        for (int i = 0; i < NUM_BARRAS; i++) {
            direccionBarras[i] = (i % 2 == 0);
        }
    }

    @Override
    public void comenzar() {
        estado = Estado.FLASH;
        flashActual = 0;
        nivelGrisActual = 0;
        subiendo = true;
        tiempoNivel = 0;
        opacidadFlash = 0;
        tiempoBarras = 0;
        barrasCompletadas = false;
        tiempoPausa = 0;
        puntoMedio = false;

        for (int i = 0; i < NUM_BARRAS; i++) {
            progresoBarras[i] = 0;
            rotacionPokebolas[i] = 0;
            timerRotacion[i] = 0;
        }
    }

    @Override
    public void actualizar(float dt) {
        if (estado == Estado.TERMINADA)
            return;

        switch (estado) {
            case FLASH:
                actualizarFlash(dt);
                break;
            case BARRAS:
                actualizarBarras(dt);
                break;
            case PAUSA:
                actualizarPausa(dt);
                break;
            case SALIENDO:
                actualizarSalida(dt);
                break;
            case TERMINADA:
                break;
        }
    }

    private void actualizarFlash(float dt) {
        tiempoNivel += dt;

        if (tiempoNivel >= TIEMPO_NIVEL) {
            tiempoNivel = 0;

            if (subiendo) {
                nivelGrisActual++;
                if (nivelGrisActual >= NIVELES_GRIS) {
                    // Llegó al máximo, empezar a bajar
                    subiendo = false;
                    nivelGrisActual = NIVELES_GRIS - 2;
                }
            } else {
                nivelGrisActual--;
                if (nivelGrisActual < 0) {
                    // Flash completado, pasar al siguiente
                    flashActual++;
                    if (flashActual >= NUM_FLASHES) {
                        estado = Estado.BARRAS;
                        tiempoBarras = 0;
                        return;
                    }
                    subiendo = true;
                    nivelGrisActual = 0;
                }
            }

            opacidadFlash = GRIS_NIVELES[Math.max(0, Math.min(NIVELES_GRIS - 1, nivelGrisActual))];
        }
    }

    private void actualizarBarras(float dt) {
        tiempoBarras += dt;
        barrasCompletadas = true;

        for (int i = 0; i < NUM_BARRAS; i++) {
            float tiempoBarra = tiempoBarras - (i * OFFSET_ENTRE_BARRAS);

            if (tiempoBarra > 0) {
                float progreso = Math.min(PROGRESO_MAXIMO, (tiempoBarra * VELOCIDAD_BARRA) / Consts.ANCHO);
                progresoBarras[i] = progreso;

                // Rotacion
                timerRotacion[i] += dt;
                if (timerRotacion[i] >= TIEMPO_ROTACION) {
                    timerRotacion[i] = 0;
                    if (direccionBarras[i]) {
                        rotacionPokebolas[i] += ANGULO_POR_SALTO;
                    } else {
                        rotacionPokebolas[i] -= ANGULO_POR_SALTO;
                    }
                }

                if (progreso < PROGRESO_MAXIMO) {
                    barrasCompletadas = false;
                }
            } else {
                barrasCompletadas = false;
            }
        }

        if (barrasCompletadas) {
            estado = Estado.PAUSA;
            tiempoPausa = 0;
            puntoMedio = true;
        }
    }

    private void actualizarPausa(float dt) {
        tiempoPausa += dt;
        if (tiempoPausa >= DURACION_PAUSA) {
            estado = Estado.SALIENDO;
            tiempoSalida = 0;
        }
    }

    private void actualizarSalida(float dt) {
        tiempoSalida += dt;
        opacidadSalida = Math.max(0.0f, 1.0f - (tiempoSalida / DURACION_SALIDA));

        if (tiempoSalida >= DURACION_SALIDA) {
            estado = Estado.TERMINADA;
        }
    }

    @Override
    public void dibujar(SpriteBatch batch) {
        if (estado == Estado.TERMINADA)
            return;

        switch (estado) {
            case FLASH:
                dibujarFlash(batch);
                break;
            case BARRAS:
                dibujarBarras(batch);
                break;
            case PAUSA:
                dibujarPausa(batch);
                break;
            case SALIENDO:
                dibujarSalida(batch);
                break;
            case TERMINADA:
                break;
        }
    }

    private void dibujarFlash(SpriteBatch batch) {
        if (opacidadFlash <= 0)
            return;
        Color colorGris = new Color(0.2f, 0.2f, 0.2f, opacidadFlash);
        Textura.dibujarRect(batch, 0, 0, Consts.ANCHO, Consts.ALTO, colorGris);
    }

    private void dibujarBarras(SpriteBatch batch) {
        // Dibujar barras negras
        for (int i = 0; i < NUM_BARRAS; i++) {
            // Se dibuja una barras en y = 0, y = 32, y = 64, y = 96, y = 128
            float y = i * ALTO_BARRA;

            // La barra negra nunca debe exceder el ancho de la pantalla (1.0f)
            float progreso = Math.min(1.0f, progresoBarras[i]);

            // Redondear el ancho a píxeles enteros
            int anchoBarra = Math.round(progreso * Consts.ANCHO);

            if (anchoBarra > 0) {
                int x;
                // Dirección inicial de las barritas: der o izq
                if (direccionBarras[i]) {
                    x = 0;
                } else {
                    x = (int) Consts.ANCHO - anchoBarra;
                }
                Textura.dibujarRect(
                        batch,
                        x,
                        (int) y,
                        anchoBarra,
                        (int) ALTO_BARRA,
                        Color.BLACK);
            }
        }

        // Dibujar pokebolas con rotacion
        for (int i = 0; i < NUM_BARRAS; i++) {
            // Permitir dibujar hasta que alcance PROGRESO_MAXIMO
            if (progresoBarras[i] > 0 && progresoBarras[i] <= PROGRESO_MAXIMO) {
                float y = i * ALTO_BARRA;
                float x;
                float centroY = y + (ALTO_BARRA / 2);

                if (direccionBarras[i]) {
                    x = progresoBarras[i] * Consts.ANCHO;
                } else {
                    x = Consts.ANCHO - (progresoBarras[i] * Consts.ANCHO);
                }

                Sprites.POKEBOLA.dibujar(
                        batch,
                        (int) (x - 16),
                        (int) (centroY - 15),
                        rotacionPokebolas[i],
                        1, 1,
                        false, false);
            }
        }
    }

    private void dibujarPausa(SpriteBatch batch) {
        // Pantalla completamente negra durante la pausa
        Textura.dibujarRect(batch, 0, 0, Consts.ANCHO, Consts.ALTO, Color.BLACK);
    }

    private void dibujarSalida(SpriteBatch batch) {
        Color colorNegro = new Color(0.0f, 0.0f, 0.0f, opacidadSalida);
        Textura.dibujarRect(batch, 0, 0, Consts.ANCHO, Consts.ALTO, colorNegro);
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