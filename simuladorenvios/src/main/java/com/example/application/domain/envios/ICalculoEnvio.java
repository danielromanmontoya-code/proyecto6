package com.example.application.domain.envios;

/**
 * Interfaz que define el contrato para calcular envíos.
 * Implementada por diferentes tipos de envío.
 */
public interface ICalculoEnvio {
    
    /**
     * Obtiene el nombre del tipo de envío
     */
    String nombre();
    
    /**
     * Obtiene la categoría del envío
     */
    String categoria();
    
    /**
     * Calcula el costo del envío basado en el peso en kilogramos
     * @param peso Peso en kilogramos
     * @return Costo del envío
     */
    double calcular(double peso);
    
    /**
     * Obtiene la etiqueta descriptiva del envío
     */
    default String etiqueta() {
        return nombre() + " - " + categoria();
    }
    
    /**
     * Obtiene la moneda utilizada para el cálculo
     */
    default String getMoneda() {
        return "USD";
    }
}
