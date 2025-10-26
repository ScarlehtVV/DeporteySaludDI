package com.mycompany;

import javax.swing.*;
import java.awt.*;

public class PanelGestionUsuarios extends JPanel {

    private JTextField txtNombre;
    private JSpinner spnEdad, spnAltura, spnPeso;
    private JComboBox<String> cbGenero, cbActividad, cbObjetivo;
    private DefaultListModel<String> modeloHistorial;
    private JList<String> listaHistorial;

    public PanelGestionUsuarios() {
        setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 8, 8, 8);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        
        JLabel lblNombre = new JLabel("Nombre:");
        txtNombre = new JTextField(15);
        gbc.gridx = 0; gbc.gridy = 0; add(lblNombre, gbc);
        gbc.gridx = 1; add(txtNombre, gbc);

        
        JLabel lblEdad = new JLabel("Edad:");
        spnEdad = new JSpinner(new SpinnerNumberModel(18, 1, 120, 1));
        gbc.gridx = 0; gbc.gridy = 1; add(lblEdad, gbc);
        gbc.gridx = 1; add(spnEdad, gbc);

        
        JLabel lblGenero = new JLabel("Género:");
        cbGenero = new JComboBox<>(new String[]{"Masculino", "Femenino"});
        gbc.gridx = 0; gbc.gridy = 2; add(lblGenero, gbc);
        gbc.gridx = 1; add(cbGenero, gbc);

        
        JLabel lblAltura = new JLabel("Altura (m):");
        spnAltura = new JSpinner(new SpinnerNumberModel(1.70, 0.5, 2.5, 0.01));
        gbc.gridx = 0; gbc.gridy = 3; add(lblAltura, gbc);
        gbc.gridx = 1; add(spnAltura, gbc);

        
        JLabel lblPeso = new JLabel("Peso (kg):");
        spnPeso = new JSpinner(new SpinnerNumberModel(70.0, 20.0, 200.0, 0.1));
        gbc.gridx = 0; gbc.gridy = 4; add(lblPeso, gbc);
        gbc.gridx = 1; add(spnPeso, gbc);

        
        JLabel lblActividad = new JLabel("Nivel actividad física:");
        cbActividad = new JComboBox<>(new String[]{"Sedentario", "Ligero", "Moderado", "Intenso"});
        gbc.gridx = 0; gbc.gridy = 5; add(lblActividad, gbc);
        gbc.gridx = 1; add(cbActividad, gbc);

        
        JLabel lblObjetivo = new JLabel("Objetivo:");
        cbObjetivo = new JComboBox<>(new String[]{"Perder peso", "Ganar masa muscular", "Mejorar resistencia"});
        gbc.gridx = 0; gbc.gridy = 6; add(lblObjetivo, gbc);
        gbc.gridx = 1; add(cbObjetivo, gbc);

        
        JButton btnGuardar = new JButton("Guardar perfil");
        gbc.gridx = 0; gbc.gridy = 7; gbc.gridwidth = 2; add(btnGuardar, gbc);

        
        modeloHistorial = new DefaultListModel<>();
        listaHistorial = new JList<>(modeloHistorial);
        JScrollPane scrollHistorial = new JScrollPane(listaHistorial);
        scrollHistorial.setPreferredSize(new Dimension(400, 150));
        gbc.gridx = 0; gbc.gridy = 8; gbc.gridwidth = 2; add(scrollHistorial, gbc);

        
        btnGuardar.addActionListener(e -> {
            String nombre = txtNombre.getText();
            int edad = (Integer) spnEdad.getValue();
            String genero = (String) cbGenero.getSelectedItem();
            double altura = (Double) spnAltura.getValue();
            double peso = (Double) spnPeso.getValue();
            String actividad = (String) cbActividad.getSelectedItem();
            String objetivo = (String) cbObjetivo.getSelectedItem();

           
            String registro = String.format("%s | Edad: %d | Género: %s | Altura: %.2f m | Peso: %.1f kg | Actividad: %s | Objetivo: %s",
                    nombre, edad, genero, altura, peso, actividad, objetivo);
            modeloHistorial.addElement(registro);

            JOptionPane.showMessageDialog(this, "Perfil guardado correctamente.");
        });
    }
}
