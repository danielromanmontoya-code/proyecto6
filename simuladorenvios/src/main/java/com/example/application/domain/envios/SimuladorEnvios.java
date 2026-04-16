package com.example.application.domain.envios;

/**
 * Clase de prueba simple para demostrar el funcionamiento del cotizador
 */
public class SimuladorEnvios {
    
    public static void main(String[] args) {
        System.out.println("=== COTIZADOR DE ENVÍOS ===\n");
        
        // Obtener los envíos disponibles del catálogo
        var envios = CatalogoEnvios.obtenerEnvios();
        
        // Pruebas con diferentes pesos
        double[] pesos = {5.0, 10.0, 25.0};
        
        for (ICalculoEnvio envio : envios) {
            System.out.println("📦 " + envio.etiqueta());
            System.out.println("   " + envio.categoria());
            
            for (double peso : pesos) {
                double costo = envio.calcular(peso);
                System.out.printf("   %s kg → $%.2f %s\n", peso, costo, envio.getMoneda());
            }
            System.out.println();
        }
    }
}
