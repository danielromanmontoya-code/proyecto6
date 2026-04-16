package com.example.application.views;

import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.html.H1;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.router.PageTitle;
import com.vaadin.flow.router.Route;
import com.vaadin.flow.theme.lumo.LumoUtility;

@Route("")
@PageTitle("Cotizador de Envíos")
public class MainLayout extends VerticalLayout {

    public MainLayout() {
        setPadding(true);
        setSpacing(true);
        
        // Encabezado
        var header = new Div();
        var title = new H1("📦 Cotizador de Envíos");
        title.addClassNames(LumoUtility.FontSize.LARGE, LumoUtility.Margin.MEDIUM);
        header.add(title);
        
        add(header);
        add(new SimuladorView());
    }
}
