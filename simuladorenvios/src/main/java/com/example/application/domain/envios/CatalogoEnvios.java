package com.example.application.domain.envios;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Catálogo/Repositorio que proporciona acceso a todos los tipos de envío disponibles.
 * Utiliza copia defensiva para mantener encapsulación.
 */
public class CatalogoEnvios {
    
    private static final List<ICalculoEnvio> ENVIOS_DISPONIBLES;
    
    static {
        // Inicializar lista estática con todos los tipos de envío
        List<ICalculoEnvio> envios = new ArrayList<>();
        envios.add(new EnvioLocal());
        envios.add(new EnvioNacional());
        envios.add(new EnvioInternacional());
        ENVIOS_DISPONIBLES = Collections.unmodifiableList(envios);
    }
    
    private CatalogoEnvios() {
        // Clase utilitaria, no se debe instanciar
    }
    
    /**
     * Retorna una copia defensiva de la lista de envíos disponibles
     * @return Lista de envíos disponibles
     */
    public static List<ICalculoEnvio> obtenerEnvios() {
        return new ArrayList<>(ENVIOS_DISPONIBLES);
    }
    
    /**
     * Obtiene un envío específico por su nombre
     * @param nombre Nombre del envío
     * @return El envío si existe, null en caso contrario
     */
    public static ICalculoEnvio obtenerEnvioPorNombre(String nombre) {
        return ENVIOS_DISPONIBLES.stream()
            .filter(envio -> envio.nombre().equals(nombre))
            .findFirst()
            .orElse(null);
    }
    
    /**
     * Retorna la cantidad de tipos de envío disponibles
     */
    public static int cantidadDisponibles() {
        return ENVIOS_DISPONIBLES.size();
    }
}
