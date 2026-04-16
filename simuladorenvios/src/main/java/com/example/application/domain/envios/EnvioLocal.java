package com.example.application.domain.envios;

/**
 * Clase que representa envíos locales dentro de la ciudad.
 * Fórmula: $5 + (peso × $0.50)
 */
public class EnvioLocal extends CalculoEnvio {
    
    public EnvioLocal() {
        super("Envío Local", "Dentro de la ciudad", 5.0, 0.50);
    }
    
    @Override
    public double calcular(double peso) {
        if (peso <= 0) {
            throw new IllegalArgumentException("El peso debe ser mayor a 0 kg");
        }
        return getPrecioBase() + (peso * getPrecioPorKilo());
    }
}
