/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany;

import javax.swing.*;
import java.awt.*;

public class PanelRegistro extends JPanel {
    private AppSalud app;
    
    public PanelRegistro(AppSalud app) {
        this.app = app;
        setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        
        JLabel titulo = new JLabel("Registro de Usuario");
        titulo.setFont(new Font("Arial", Font.BOLD, 24));
        
        JLabel lblNombre = new JLabel("Nombre completo:");
        JTextField txtNombre = new JTextField(15);
        
        JLabel lblUsername = new JLabel("Usuario:");
        JTextField txtUsername = new JTextField(15);
        
        JLabel lblPassword = new JLabel("Contraseña:");
        JPasswordField txtPassword = new JPasswordField(15);
        
        JLabel lblConfirm = new JLabel("Confirmar contraseña:");
        JPasswordField txtConfirm = new JPasswordField(15);
        
        JButton btnRegistrar = new JButton("Registrarse");
        JButton btnVolver = new JButton("Volver");
        
        JLabel lblMensaje = new JLabel(" ");
        lblMensaje.setForeground(Color.RED);
        
        
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 2;
        add(titulo, gbc);
        
        gbc.gridwidth = 1;
        gbc.gridx = 0; gbc.gridy = 1; add(lblNombre, gbc);
        gbc.gridx = 1; add(txtNombre, gbc);
        
        gbc.gridx = 0; gbc.gridy = 2; add(lblUsername, gbc);
        gbc.gridx = 1; add(txtUsername, gbc);
        
        gbc.gridx = 0; gbc.gridy = 3; add(lblPassword, gbc);
        gbc.gridx = 1; add(txtPassword, gbc);
        
        gbc.gridx = 0; gbc.gridy = 4; add(lblConfirm, gbc);
        gbc.gridx = 1; add(txtConfirm, gbc);
        
        gbc.gridx = 0; gbc.gridy = 5; add(btnRegistrar, gbc);
        gbc.gridx = 1; add(btnVolver, gbc);
        
        gbc.gridx = 0; gbc.gridy = 6; gbc.gridwidth = 2;
        add(lblMensaje, gbc);
        
        
        btnRegistrar.addActionListener(e -> {
            String nombre = txtNombre.getText();
            String username = txtUsername.getText();
            String password = new String(txtPassword.getPassword());
            String confirm = new String(txtConfirm.getPassword());
            
            if (nombre.isEmpty() || username.isEmpty() || password.isEmpty()) {
                lblMensaje.setText("Complete todos los campos");
                return;
            }
            
            if (!password.equals(confirm)) {
                lblMensaje.setText("Las contraseñas no coinciden");
                return;
            }
            
            if (password.length() < 4) {
                lblMensaje.setText("La contraseña debe tener al menos 4 caracteres");
                return;
            }
            
            GestorUsuarios gestor = GestorUsuarios.getInstancia();
            if (gestor.registrarUsuario(username, password, nombre)) {
                lblMensaje.setForeground(Color.GREEN);
                lblMensaje.setText("Registro exitoso. Ahora puede iniciar sesión");
                Timer timer = new Timer(2000, evt -> app.mostrarPanelLogin());
                timer.setRepeats(false);
                timer.start();
            } else {
                lblMensaje.setForeground(Color.RED);
                lblMensaje.setText("El usuario ya existe");
            }
        });
        
        
        btnVolver.addActionListener(e -> {
            app.mostrarPanelLogin();
        });
    }
}
