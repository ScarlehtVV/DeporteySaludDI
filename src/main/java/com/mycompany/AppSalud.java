package com.mycompany;
import javax.swing.*;
import java.awt.*;

public class AppSalud extends JFrame {

    private CardLayout cardLayout;
    private JPanel panelPrincipal;
    private JMenuBar menuBar;

    public AppSalud() {
        super("App de Deporte y Salud");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(900, 700);
        setLocationRelativeTo(null);

        cardLayout = new CardLayout();
        panelPrincipal = new JPanel(cardLayout);

      
        panelPrincipal.add(new PanelLogin(this), "Login");
        panelPrincipal.add(new PanelRegistro(this), "Registro");
        
       
        panelPrincipal.add(new PanelInicio(), "Inicio");
        panelPrincipal.add(new PanelPerfil(), "Perfil");
        panelPrincipal.add(new PanelEntrenamientos(), "Entrenamientos");
        panelPrincipal.add(new PanelIMC(), "IMC");
        panelPrincipal.add(new PanelProgreso(), "Progreso");
        panelPrincipal.add(new PanelExportarExcel(), "Excel"); 

       
        crearMenu();

        add(panelPrincipal);
        
        
        mostrarPanelLogin();
        setVisible(true);
    }
    
    private void crearMenu() {
        menuBar = new JMenuBar();
        JMenu menu = new JMenu("Menu");

        JMenuItem mInicio = new JMenuItem("Inicio");
        JMenuItem mPerfil = new JMenuItem("Mi Perfil");
        JMenuItem mEntrenamientos = new JMenuItem("Entrenamientos");
        JMenuItem mIMC = new JMenuItem("Cálculo IMC");
        JMenuItem mProgreso = new JMenuItem("Progreso");
        JMenuItem mExcel = new JMenuItem("Exportar a Excel"); 
        JMenuItem mCerrarSesion = new JMenuItem("Cerrar Sesión");

        mInicio.addActionListener(e -> cardLayout.show(panelPrincipal, "Inicio"));
        mPerfil.addActionListener(e -> {
            Component[] components = panelPrincipal.getComponents();
            for (int i = 0; i < components.length; i++) {
                if (components[i] instanceof PanelPerfil) {
                    panelPrincipal.remove(i);
                    panelPrincipal.add(new PanelPerfil(), "Perfil", i);
                    break;
                }
            }
            cardLayout.show(panelPrincipal, "Perfil");
        });
        mEntrenamientos.addActionListener(e -> {
            Component[] components = panelPrincipal.getComponents();
            for (int i = 0; i < components.length; i++) {
                if (components[i] instanceof PanelEntrenamientos) {
                    panelPrincipal.remove(i);
                    panelPrincipal.add(new PanelEntrenamientos(), "Entrenamientos", i);
                    break;
                }
            }
            cardLayout.show(panelPrincipal, "Entrenamientos");
        });
        mIMC.addActionListener(e -> cardLayout.show(panelPrincipal, "IMC"));
        mProgreso.addActionListener(e -> {
            Component[] components = panelPrincipal.getComponents();
            for (int i = 0; i < components.length; i++) {
                if (components[i] instanceof PanelProgreso) {
                    panelPrincipal.remove(i);
                    panelPrincipal.add(new PanelProgreso(), "Progreso", i);
                    break;
                }
            }
            cardLayout.show(panelPrincipal, "Progreso");
        });
        mExcel.addActionListener(e -> {
            Component[] components = panelPrincipal.getComponents();
            for (int i = 0; i < components.length; i++) {
                if (components[i] instanceof PanelExportarExcel) {
                    panelPrincipal.remove(i);
                    panelPrincipal.add(new PanelExportarExcel(), "Excel", i);
                    break;
                }
            }
            cardLayout.show(panelPrincipal, "Excel");
        });
        mCerrarSesion.addActionListener(e -> {
            GestorUsuarios.getInstancia().cerrarSesion();
            mostrarPanelLogin();
        });

        menu.add(mInicio);
        menu.add(mPerfil);
        menu.add(mEntrenamientos);
        menu.add(mIMC);
        menu.add(mProgreso);
        menu.add(mExcel); 
        menu.addSeparator();
        menu.add(mCerrarSesion);
        menuBar.add(menu);
    }
    
    public void mostrarPanelLogin() {
        setJMenuBar(null);
        cardLayout.show(panelPrincipal, "Login");
    }
    
    public void mostrarPanelRegistro() {
        setJMenuBar(null);
        cardLayout.show(panelPrincipal, "Registro");
    }
    
    public void mostrarPanelPrincipal() {
        setJMenuBar(menuBar);
        cardLayout.show(panelPrincipal, "Inicio");
        revalidate();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(AppSalud::new);
    }
}