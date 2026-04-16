@echo off
REM Script para ejecutar el Cotizador de Envíos
REM Directorio del proyecto
cd /d "C:\Users\CESDE\Documents\Actividad6\simuladorenvios"

REM Ruta de Maven
set MAVEN_HOME=C:\Users\CESDE\maven\apache-maven-3.9.4

REM Ejecutar la aplicación
echo.
echo ================================================================
echo   COTIZADOR DE ENVIOS - APLICACION VAADIN
echo ================================================================
echo.
echo Compilando e iniciando la aplicación...
echo El servidor estará disponible en: http://localhost:8080
echo.
echo Presiona CTRL+C para detener la aplicación.
echo.

%MAVEN_HOME%\bin\mvn.cmd clean spring-boot:run

pause
