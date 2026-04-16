package com.example.application.views;

import com.example.application.domain.envios.CatalogoEnvios;
import com.example.application.domain.envios.ICalculoEnvio;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.combobox.ComboBox;
import com.vaadin.flow.component.formlayout.FormLayout;
import com.vaadin.flow.component.html.H2;
import com.vaadin.flow.component.html.Paragraph;
import com.vaadin.flow.component.notification.Notification;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.textfield.NumberField;

public class SimuladorView extends VerticalLayout {

    private final ComboBox<ICalculoEnvio> tipoEnvioCombo;
    private final NumberField pesoField;
    private final Paragraph resultadoText;
    private final Paragraph categoriaText;
    private Button calcularBtn;

    public SimuladorView() {
        addClassName("simulador-view");
        setPadding(true);
        setSpacing(true);
        
        // Título
        var titulo = new H2("Cotizador de Envíos");
        add(titulo);
        
        // Párrafo de categoría (inicializar primero)
        categoriaText = new Paragraph("Selecciona un tipo de envío");
        categoriaText.addClassName("categoria-text");
        
        // ComboBox para seleccionar tipo de envío
        tipoEnvioCombo = new ComboBox<>("Tipo de Envío");
        tipoEnvioCombo.setItems(CatalogoEnvios.obtenerEnvios());
        tipoEnvioCombo.setItemLabelGenerator(ICalculoEnvio::nombre);
        tipoEnvioCombo.setWidth("100%");
        
        // Cuando cambia el combo, actualiza la descripción
        tipoEnvioCombo.addValueChangeListener(event -> {
            if (event.getValue() != null) {
                categoriaText.setText("📍 " + event.getValue().categoria());
            }
        });
        
        // Campo para ingresar peso
        pesoField = new NumberField("Peso (kg)");
        pesoField.setMin(0.1);
        pesoField.setStep(0.1);
        pesoField.setWidth("100%");
        pesoField.setPlaceholder("Ingresa el peso en kilogramos");
        
        // Botón Calcular
        calcularBtn = new Button("Calcular", event -> calcularCosto());
        calcularBtn.setWidth("100%");
        calcularBtn.getStyle().set("cursor", "pointer");
        
        // Párrafo para mostrar resultado
        resultadoText = new Paragraph();
        resultadoText.addClassName("resultado-text");
        resultadoText.getStyle()
            .set("font-size", "1.5rem")
            .set("font-weight", "bold")
            .set("color", "#2e7d32")
            .set("margin-top", "2rem");
        
        // FormLayout para organizar los campos
        FormLayout formLayout = new FormLayout();
        formLayout.add(tipoEnvioCombo, pesoField, calcularBtn);
        formLayout.setColspan(tipoEnvioCombo, 2);
        formLayout.setColspan(pesoField, 2);
        formLayout.setColspan(calcularBtn, 2);
        
        // Agregar componentes
        add(formLayout, categoriaText, resultadoText);
        
        setMaxWidth("600px");
        getStyle().set("margin", "0 auto");
    }

    private void calcularCosto() {
        if (tipoEnvioCombo.getValue() == null) {
            mostrarError("Por favor selecciona un tipo de envío");
            return;
        }
        
        if (pesoField.getValue() == null || pesoField.getValue() <= 0) {
            mostrarError("Por favor ingresa un peso válido (mayor a 0 kg)");
            return;
        }
        
        try {
            ICalculoEnvio envioSeleccionado = tipoEnvioCombo.getValue();
            double peso = pesoField.getValue();
            double costo = envioSeleccionado.calcular(peso);
            String moneda = envioSeleccionado.getMoneda();
            
            resultadoText.setText(
                String.format("💰 Costo: $%.2f %s", costo, moneda)
            );
            
        } catch (IllegalArgumentException e) {
            mostrarError("Error: " + e.getMessage());
        } catch (Exception e) {
            mostrarError("Error inesperado: " + e.getMessage());
        }
    }
    
    private void mostrarError(String mensaje) {
        Notification.show(mensaje, 3000, Notification.Position.TOP_CENTER);
        resultadoText.setText("");
    }
}
