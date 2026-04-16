package com.example.application.domain.envios;

/**
 * Clase abstracta que proporciona la funcionalidad base para todos los tipos de envío.
 * Implementa encapsulación con atributos privados y getters/setters con validación.
 */
public abstract class CalculoEnvio implements ICalculoEnvio {
    
    private String nombre;
    private String categoria;
    private double precioBase;
    private double precioPorKilo;
    
    /**
     * Constructor protegido para uso de subclases
     */
    protected CalculoEnvio(String nombre, String categoria, double precioBase, double precioPorKilo) {
        setNombre(nombre);
        setCategoria(categoria);
        setPrecioBase(precioBase);
        setPrecioPorKilo(precioPorKilo);
    }
    
    @Override
    public String nombre() {
        return this.nombre;
    }
    
    @Override
    public String categoria() {
        return this.categoria;
    }
    
    public double getPrecioBase() {
        return precioBase;
    }
    
    public double getPrecioPorKilo() {
        return precioPorKilo;
    }
    
    // Setters con validación
    public void setNombre(String nombre) {
        if (nombre == null || nombre.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre no puede estar vacío");
        }
        this.nombre = nombre;
    }
    
    public void setCategoria(String categoria) {
        if (categoria == null || categoria.trim().isEmpty()) {
            throw new IllegalArgumentException("La categoría no puede estar vacía");
        }
        this.categoria = categoria;
    }
    
    public void setPrecioBase(double precioBase) {
        if (precioBase < 0) {
            throw new IllegalArgumentException("El precio base no puede ser negativo");
        }
        this.precioBase = precioBase;
    }
    
    public void setPrecioPorKilo(double precioPorKilo) {
        if (precioPorKilo < 0) {
            throw new IllegalArgumentException("El precio por kilo no puede ser negativo");
        }
        this.precioPorKilo = precioPorKilo;
    }
    
    /**
     * Método abstracto que cada subclase debe implementar con su propia lógica
     */
    @Override
    public abstract double calcular(double peso);
    
    @Override
    public String toString() {
        return etiqueta();
    }
}
