package com.mycompany;

import javax.swing.*;
import java.awt.*;
import java.net.URL;

public class PanelInicio extends JPanel {
    public PanelInicio() {
        setLayout(new BorderLayout(10, 10));
        setBackground(Color.WHITE);

        
        JPanel panelTitulo = new JPanel();
        panelTitulo.setBackground(Color.WHITE);
        JLabel titulo = new JLabel("Bienvenido a tu App de Salud y Deporte");
        titulo.setFont(new Font("Arial", Font.BOLD, 20));
        panelTitulo.add(titulo);
        add(panelTitulo, BorderLayout.NORTH);

        
        JPanel panelImagen = new JPanel(new BorderLayout());
        panelImagen.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        panelImagen.setBackground(Color.WHITE);
        
        try {
            URL url = new URL("https://i.pinimg.com/originals/0b/31/f3/0b31f3d01bc78b80728bd95dd9be78cf.jpg");
            ImagenEscalada img = new ImagenEscalada(url);
            panelImagen.add(img, BorderLayout.CENTER);
        } catch (Exception e) {
            JLabel error = new JLabel("Error al cargar la imagen: " + e.getMessage());
            error.setHorizontalAlignment(SwingConstants.CENTER);
            panelImagen.add(error, BorderLayout.CENTER);
            e.printStackTrace();
        }

        add(panelImagen, BorderLayout.CENTER);
    }
}


