package com.example.application.domain.envios;

/**
 * Clase que representa envíos nacionales entre ciudades.
 * Fórmula: $15 + (peso × $1.20)
 */
public class EnvioNacional extends CalculoEnvio {
    
    public EnvioNacional() {
        super("Envío Nacional", "Entre ciudades del país", 15.0, 1.20);
    }
    
    @Override
    public double calcular(double peso) {
        if (peso <= 0) {
            throw new IllegalArgumentException("El peso debe ser mayor a 0 kg");
        }
        return getPrecioBase() + (peso * getPrecioPorKilo());
    }
}
