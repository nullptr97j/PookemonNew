package io.github.utp.juego.pokemon;

import io.github.utp.batalla.CalculadoraDaño.Efectividad;

public enum Tipo {
    NORMAL,
    FUEGO,
    AGUA,
    PLANTA,
    ELECTRICO;

    private Tipo fuerteContra;
    private Tipo debilContra;

    static {
        NORMAL.fuerteContra = null;
        NORMAL.debilContra = null;

        FUEGO.fuerteContra = PLANTA;
        FUEGO.debilContra = AGUA;

        AGUA.fuerteContra = FUEGO;
        AGUA.debilContra = PLANTA;

        PLANTA.fuerteContra = AGUA;
        PLANTA.debilContra = FUEGO;

        ELECTRICO.fuerteContra = AGUA;
        ELECTRICO.debilContra = PLANTA;
    }

    public Efectividad obtenerEfectividadContra(Tipo defensor) {
        if (fuerteContra == defensor) return Efectividad.valueOf(null, null);
        if (debilContra == defensor) return Efectividad.Debil;
        return Efectividad.Normal;
    }
}