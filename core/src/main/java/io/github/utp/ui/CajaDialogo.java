package io.github.utp.ui;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.math.Vector2;

import io.github.utp.entidad.Entidad;
import io.github.utp.entidad.EntidadBuilder;
import io.github.utp.juego.Entrada;
import io.github.utp.recursos.Audio;
import io.github.utp.recursos.Fuente;
import io.github.utp.recursos.Sprites;
import io.github.utp.sistemas.ObservadorDialogo;

public class CajaDialogo extends Entidad implements ObservadorDialogo {
    
    private enum Estado { OCULTO, ESCRIBIENDO, ESPERANDO }
    private Estado estado = Estado.OCULTO;

    private static final float TIEMPO_CARACTER = 1.0f/30.0f;
    private static final float TIEMPO_FLECHA = 0.1f;  // Tiempo entre cada "salto"
    private static final int OFFSET_FLECHA = 2; 
    
    private static final int MARGIN_X = 1;
    private static final int MARGIN_Y = 3;

    private static final int PADDING_X = 15;
    private static final int PADDING_Y = 7;

    private Fuente fuente;
    private Entrada entrada;
    
    private String textoCompleto = "";
    private String textoVisible = "";
    private int indiceCaracter = 0;
    private float temporizador = 0;
    private String mensajes[];

    private int mensajeActualIdx = 0;
    private int ancho = 0;

    private int flechaFrame = 0;
    private float flechaTimer = TIEMPO_FLECHA;

    private Runnable onCerrar;

    public CajaDialogo(Fuente fuente, Entrada entrada) {
        super(
            new EntidadBuilder().conPosicion(MARGIN_X, MARGIN_Y),
            Sprites.CAJA_DIALOGO
        );
        this.fuente = fuente;
        this.entrada = entrada;
        ancho = Sprites.CAJA_DIALOGO.getAncho()-(PADDING_X * 2);
    }

    public void setOnCerrar(Runnable onCerrar) {
        this.onCerrar = onCerrar;
    }

    @Override
    public void onMensajes(String mensajes[]) {
        this.mensajeActualIdx = -1;
        this.mensajes = mensajes;
        siguienteMensaje();
    }

    String procesarMensaje(String msg) {
        String[] palabras = msg.split(" ");

        StringBuffer buffer = new StringBuffer();
        int anchoLinea = 0;
        int anchoEspacio = fuente.calcularAnchoTexto(" ");

        for (String palabra : palabras) {
            int anchoPalabra = fuente.calcularAnchoTexto(palabra);
            if (anchoLinea + anchoPalabra + anchoEspacio >= this.ancho) {
                anchoLinea = 0;
                buffer.append('\n');
            }
            anchoLinea += anchoPalabra + anchoEspacio;
            buffer.append(palabra);
            buffer.append(' ');
        }
        return buffer.toString().trim();
    }

    public void siguienteMensaje() {
        this.mensajeActualIdx++;
        if (mensajeActualIdx >= this.mensajes.length) {
            estado = Estado.OCULTO;
            if (onCerrar != null) {
                onCerrar.run();
            }
            return;
        }

        this.textoVisible = "";
        this.indiceCaracter = 0;
        this.temporizador = 0;
        this.estado = Estado.ESCRIBIENDO;
        
        this.textoCompleto = procesarMensaje(this.mensajes[this.mensajeActualIdx]);
    }

    public void actualizar(float dt) {
        flechaTimer -= dt;
        if (flechaTimer <= 0) {
            flechaTimer = TIEMPO_FLECHA;
            flechaFrame = (flechaFrame + 1) % 4;
        }

        if (estado == Estado.ESCRIBIENDO) {
            temporizador += dt;
            while (temporizador >= TIEMPO_CARACTER && indiceCaracter < textoCompleto.length()) {
                temporizador -= TIEMPO_CARACTER;
                indiceCaracter++;
            }
            textoVisible = textoCompleto.substring(0, indiceCaracter);

            if (indiceCaracter >= textoCompleto.length()) {
                estado = Estado.ESPERANDO;
            }
        } 
        else if (estado == Estado.ESPERANDO) {
            if (entrada.botonPresionado(Entrada.Boton.A)) {
                siguienteMensaje();
                Audio.CLICK_SFX.reproducir();
            }
        }
    }

    @Override
    public void dibujar(SpriteBatch batch) {
        if (estado == Estado.OCULTO) return;

        super.dibujar(batch);

        Vector2 finalPos = fuente.dibujarTexto(
            batch, 
            textoVisible, 
            (int)x + PADDING_X, 
            (int)y + PADDING_Y,
            new Color(0x636163ff),
            new Color(0xd6d2ceff)
        );

        if (estado == Estado.ESPERANDO) {
            int offset = 2;
            switch (flechaFrame) {
                case 1: offset += OFFSET_FLECHA; break;
                case 3: offset -= OFFSET_FLECHA; break;
            }
            
            Sprites.FLECHA.dibujar(
                batch,
                (int)finalPos.x + 3,
                (int)finalPos.y + offset
            );
        }
    }
}