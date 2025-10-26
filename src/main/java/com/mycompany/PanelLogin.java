/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany;

import javax.swing.*;
import java.awt.*;

public class PanelLogin extends JPanel {
    private AppSalud app;
    
    public PanelLogin(AppSalud app) {
        this.app = app;
        setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        
        JLabel titulo = new JLabel("Iniciar Sesión");
        titulo.setFont(new Font("Arial", Font.BOLD, 24));
        
        JLabel lblUsername = new JLabel("Usuario:");
        JTextField txtUsername = new JTextField(15);
        
        JLabel lblPassword = new JLabel("Contraseña:");
        JPasswordField txtPassword = new JPasswordField(15);
        
        JButton btnLogin = new JButton("Iniciar Sesión");
        JButton btnRegistro = new JButton("Registrarse");
        
        JLabel lblMensaje = new JLabel(" ");
        lblMensaje.setForeground(Color.RED);
        
       
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 2;
        add(titulo, gbc);
        
        gbc.gridwidth = 1;
        gbc.gridx = 0; gbc.gridy = 1; add(lblUsername, gbc);
        gbc.gridx = 1; add(txtUsername, gbc);
        
        gbc.gridx = 0; gbc.gridy = 2; add(lblPassword, gbc);
        gbc.gridx = 1; add(txtPassword, gbc);
        
        gbc.gridx = 0; gbc.gridy = 3; add(btnLogin, gbc);
        gbc.gridx = 1; add(btnRegistro, gbc);
        
        gbc.gridx = 0; gbc.gridy = 4; gbc.gridwidth = 2;
        add(lblMensaje, gbc);
        
        
        btnLogin.addActionListener(e -> {
            String username = txtUsername.getText();
            String password = new String(txtPassword.getPassword());
            
            if (username.isEmpty() || password.isEmpty()) {
                lblMensaje.setText("Complete todos los campos");
                return;
            }
            
            GestorUsuarios gestor = GestorUsuarios.getInstancia();
            if (gestor.iniciarSesion(username, password)) {
                lblMensaje.setForeground(Color.GREEN);
                lblMensaje.setText("Inicio de sesión exitoso");
                app.mostrarPanelPrincipal();
            } else {
                lblMensaje.setForeground(Color.RED);
                lblMensaje.setText("Usuario o contraseña incorrectos");
            }
        });
        
        
        btnRegistro.addActionListener(e -> {
            app.mostrarPanelRegistro();
        });
    }
}

