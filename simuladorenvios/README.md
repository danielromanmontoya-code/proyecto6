# 📦 Cotizador de Envíos

Aplicación web para calcular costos de envío basada en POO en Java, utilizando Vaadin como framework HTML5 y Spring Boot.

## 🎯 Funcionalidades

- ✅ Cálculo de envíos **locales**, **nacionales** e **internacionales**
- ✅ Interfaz gráfica moderna con Vaadin
- ✅ Validación de entrada con mensajes claros
- ✅ Cálculos dinámicos según peso del paquete
- ✅ Arquitectura POO con:
  - Interface `ICalculoEnvio`
  - Clase abstracta `CalculoEnvio`
  - 3+ Subclases concretas
  - Repositorio con patrón Catálogo

## 📁 Estructura del Proyecto

```
simuladorenvios/
├── src/main/java/
│   └── com/example/
│       ├── Application.java                    # Clase principal Spring Boot
│       ├── Main.java                          # Compatibilidad 
│       └── application/
│           ├── domain/envios/
│           │   ├── ICalculoEnvio.java          # Interface del contrato
│           │   ├── CalculoEnvio.java           # Clase abstracta base
│           │   ├── EnvioLocal.java             # Subclase: envío local
│           │   ├── EnvioNacional.java          # Subclase: envío nacional
│           │   ├── EnvioInternacional.java     # Subclase: envío internacional
│           │   ├── CatalogoEnvios.java         # Repositorio de envíos
│           │   └── SimuladorEnvios.java        # Demo en consola
│           └── views/
│               ├── MainLayout.java             # Layout principal
│               └── SimuladorView.java          # Vista del cotizador
├── src/main/resources/
│   └── application.properties                 # Config de la app
└── pom.xml                                     # Dependencias Maven
```

## 💰 Tarifas de Envío

### Envío Local (Dentro de la ciudad)
- **Fórmula**: $5.00 + ($0.50 × peso en kg)
- **Ejemplo**: 10 kg = $5.00 + $5.00 = **$10.00**

### Envío Nacional (Entre ciudades)
- **Fórmula**: $15.00 + ($1.20 × peso en kg)
- **Ejemplo**: 10 kg = $15.00 + $12.00 = **$27.00**

### Envío Internacional (Al extranjero)
- **Fórmula**: ($50.00 + $3.50 × peso) × 1.15 (recargo de aduanas 15%)
- **Ejemplo**: 10 kg = ($50 + $35) × 1.15 = **$97.75**

## 🚀 Cómo Ejecutar

### ⚠️ Requisito Previo: Maven
Maven debe estar instalado y disponible. Si no lo tienes:

**Opción 1: Usar el script proporcionado (RECOMENDADO)**
```bash
run.bat
```

**Opción 2: Ejecutar manualmente con Maven instalado**
```bash
mvn clean spring-boot:run
```

**Opción 3: Compilar y ejecutar JAR**
```bash
mvn clean package
java -jar target/simuladorenvios-1.0-SNAPSHOT.jar
```

### 🌐 Acceder a la Aplicación

Una vez que el servidor esté ejecutándose, abre tu navegador en:
```
http://localhost:8080
```

Deberías ver la interfaz del cotizador con:
- **ComboBox**: Seleccionar tipo de envío
- **NumberField**: Ingresar peso en kg
- **Botón**: Calcular costo
- **Resultado**: Mostrar el costo total en USD

## 🏗️ Arquitectura POO Implementada

### Interface: `ICalculoEnvio`
Define el contrato que deben cumplir todos los tipos de envío:
```java
- String nombre()
- String categoria()
- double calcular(double peso)
- String etiqueta() [default]
- String getMoneda() [default]
```

### Clase Abstracta: `CalculoEnvio`
Proporciona funcionalidad base con encapsulación:
```java
- Atributos privados: nombre, categoria, precioBase, precioPorKilo
- Getters/Setters con validación
- Método abstracto calcular(double peso)
```

### Subclases Concretas
Cada una implementa su propia lógica:
- `EnvioLocal` - Tarifa simple
- `EnvioNacional` - Tarifa intermedia
- `EnvioInternacional` - Tarifa con recargo

### Catálogo: `CatalogoEnvios`
Sistema de repositorio que:
- Mantiene lista estática e inmutable
- Retorna copias defensivas
- Busca envíos por nombre
- Facilita extensión futura

## 🧪 Pruebas Realizadas

✅ Compilación sin errores  
✅ Validación de encapsulación  
✅ Cálculos correctos en consola  
✅ Manejo de excepciones  
✅ Polimorfismo funcional  

## 📝 Requisitos Cumplidos

- [x] Interfaz `ICalculoEnvio` con métodos abstractos
- [x] Clase abstracta `CalculoEnvio` con atributos privados y validación
- [x] 3+ subclases concretas con lógica diferente
- [x] Vista Vaadin con ComboBox, NumberField y Span
- [x] Validación de entrada
- [x] Catálogo/Repositorio de cálculos predefinidos
- [x] Manejo de errores con mensajes claros
- [x] Polimorfismo real en funcionamiento

## 🔧 Tecnologías

- **Java 17**
- **Spring Boot 3.1.0**
- **Vaadin 24.0.5**
- **Maven 3.6+**

## 📄 Licencia

Libre para uso educativo

---

**Desarrollado como actividad académica CESDE**
