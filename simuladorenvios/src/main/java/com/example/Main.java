package com.example;

/**
 * Clase principal legacy - usar Application.java en su lugar
 * Esta clase se mantiene por compatibilidad
 */
@Deprecated
public class Main {
    public static void main(String[] args) {
        // Redirige a la aplicación Spring Boot
        Application.main(args);
    }
}