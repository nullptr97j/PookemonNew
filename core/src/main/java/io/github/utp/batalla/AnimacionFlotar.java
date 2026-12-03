package io.github.utp.batalla;

public class AnimacionFlotar {
    private float periodo = 1.2f;   // Segundos por ciclo completo
    private int amplitud = 2;        // Pixeles de desplazamiento
    private int pasos = 2;           // 4 posiciones: 0, 2, 0, -2
    
    private float tiempo = 0;
    private boolean activa = false;

    public AnimacionFlotar(
        float periodo,
        int amplitud
    ) {
        this.periodo = periodo;
        this.amplitud = amplitud;
    }
    
    public void actualizar(float dt) {
        tiempo = (tiempo + dt) % periodo;
        if (!activa) return;
    }
    
    /** Retorna el offset vertical actual, siempre múltiplo de 2 píxeles. */
    public int getOffsetY() {
        if (!activa) return 0;
        
        // Dividimos el periodo en PASOS segmentos
        float progreso = tiempo / periodo;          // 0.0 a 1.0
        int paso = (int)(progreso * pasos) % pasos; // 0, 1, 2, 3
        
        // Secuencia: 0 → 2 → 0 → -2 (y vuelve a 0)
        switch (paso) {
            case 0: return 0;
            case 1: return amplitud;
            default: return 0;
        }
    }
    
    public void activar() {
        activa = true;
    }
    
    public void desactivar() {
        activa = false;
    }
    
    public boolean estaActiva() {
        return activa;
    }
}