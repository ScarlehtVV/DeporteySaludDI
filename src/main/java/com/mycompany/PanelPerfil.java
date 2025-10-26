/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany;

import javax.swing.*;
import java.awt.*;

public class PanelPerfil extends JPanel {
    
    public PanelPerfil() {
        setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        
        GestorUsuarios gestor = GestorUsuarios.getInstancia();
        Usuario usuario = gestor.getUsuarioActual();
        
        if (usuario == null) {
            add(new JLabel("No hay usuario logueado"));
            return;
        }
        
        JLabel titulo = new JLabel("Mi Perfil");
        titulo.setFont(new Font("Arial", Font.BOLD, 20));
        
        JLabel lblNombre = new JLabel("Nombre: " + usuario.getNombre());
        JLabel lblUsername = new JLabel("Usuario: " + usuario.getUsername());
        
        JLabel lblEdad = new JLabel("Edad:");
        JSpinner spnEdad = new JSpinner(new SpinnerNumberModel(
            usuario.getEdad() > 0 ? usuario.getEdad() : 18, 1, 120, 1));
        
        JLabel lblGenero = new JLabel("Género:");
        JComboBox<String> cbGenero = new JComboBox<>(new String[]{"Masculino", "Femenino"});
        if (usuario.getGenero() != null) {
            cbGenero.setSelectedItem(usuario.getGenero());
        }
        
        JLabel lblAltura = new JLabel("Altura (m):");
        JTextField txtAltura = new JTextField(String.valueOf(usuario.getAltura()), 10);
        
        JLabel lblPeso = new JLabel("Peso (kg):");
        JTextField txtPeso = new JTextField(String.valueOf(usuario.getPeso()), 10);
        
        JLabel lblActividad = new JLabel("Nivel de actividad:");
        JComboBox<String> cbActividad = new JComboBox<>(new String[]{
            "Sedentario", "Ligero", "Moderado", "Intenso", "Muy Intenso"
        });
        if (usuario.getNivelActividad() != null) {
            cbActividad.setSelectedItem(usuario.getNivelActividad());
        }
        
        JLabel lblObjetivo = new JLabel("Objetivo:");
        JComboBox<String> cbObjetivo = new JComboBox<>(new String[]{
            "Perder peso", "Ganar masa muscular", "Mejorar resistencia", "Mantener"
        });
        if (usuario.getObjetivo() != null) {
            cbObjetivo.setSelectedItem(usuario.getObjetivo());
        }
        
        JButton btnGuardar = new JButton("Guardar Cambios");
        JLabel lblMensaje = new JLabel(" ");
        lblMensaje.setForeground(Color.GREEN);
        
        
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 2;
        add(titulo, gbc);
        
        gbc.gridwidth = 1;
        gbc.gridy = 1; add(lblNombre, gbc);
        gbc.gridy = 2; add(lblUsername, gbc);
        
        gbc.gridx = 0; gbc.gridy = 3; add(lblEdad, gbc);
        gbc.gridx = 1; add(spnEdad, gbc);
        
        gbc.gridx = 0; gbc.gridy = 4; add(lblGenero, gbc);
        gbc.gridx = 1; add(cbGenero, gbc);
        
        gbc.gridx = 0; gbc.gridy = 5; add(lblAltura, gbc);
        gbc.gridx = 1; add(txtAltura, gbc);
        
        gbc.gridx = 0; gbc.gridy = 6; add(lblPeso, gbc);
        gbc.gridx = 1; add(txtPeso, gbc);
        
        gbc.gridx = 0; gbc.gridy = 7; add(lblActividad, gbc);
        gbc.gridx = 1; add(cbActividad, gbc);
        
        gbc.gridx = 0; gbc.gridy = 8; add(lblObjetivo, gbc);
        gbc.gridx = 1; add(cbObjetivo, gbc);
        
        gbc.gridx = 0; gbc.gridy = 9; gbc.gridwidth = 2;
        add(btnGuardar, gbc);
        
        gbc.gridy = 10;
        add(lblMensaje, gbc);
        
        
        btnGuardar.addActionListener(e -> {
            try {
                usuario.setEdad((Integer) spnEdad.getValue());
                usuario.setGenero((String) cbGenero.getSelectedItem());
                usuario.setAltura(Double.parseDouble(txtAltura.getText()));
                usuario.setPeso(Double.parseDouble(txtPeso.getText()));
                usuario.setNivelActividad((String) cbActividad.getSelectedItem());
                usuario.setObjetivo((String) cbObjetivo.getSelectedItem());
                
                gestor.actualizarUsuario();
                lblMensaje.setText("Perfil actualizado correctamente");
            } catch (NumberFormatException ex) {
                lblMensaje.setForeground(Color.RED);
                lblMensaje.setText("Datos inválidos");
            }
        });
    }
}
