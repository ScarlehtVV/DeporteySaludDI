package com.mycompany;

import javax.swing.*;
import java.awt.*;
import java.net.URL;

public class ImagenEscalada extends JPanel {
    private Image imagen;

   
    public ImagenEscalada(String ruta) {
        imagen = new ImageIcon(ruta).getImage();
    }

   
    public ImagenEscalada(URL url) {
        imagen = new ImageIcon(url).getImage();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        if (imagen != null) {
           
            g.drawImage(imagen, 0, 0, getWidth(), getHeight(), this);
        }
    }

    @Override
    public Dimension getPreferredSize() {
        return new Dimension(600, 400);
    }
}
