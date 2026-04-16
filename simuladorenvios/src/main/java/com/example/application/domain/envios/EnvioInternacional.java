package com.example.application.domain.envios;

/**
 * Clase que representa envíos internacionales al extranjero.
 * Fórmula: ($50 + (peso × $3.50)) × 1.15 (15% de recargo por aduanas)
 */
public class EnvioInternacional extends CalculoEnvio {
    
    private static final double RECARGO_ADUANAS = 0.15;
    
    public EnvioInternacional() {
        super("Envío Internacional", "Al extranjero", 50.0, 3.50);
    }
    
    @Override
    public double calcular(double peso) {
        if (peso <= 0) {
            throw new IllegalArgumentException("El peso debe ser mayor a 0 kg");
        }
        
        double costoBase = getPrecioBase() + (peso * getPrecioPorKilo());
        double costoConRecargo = costoBase * (1 + RECARGO_ADUANAS);
        
        return costoConRecargo;
    }
}
