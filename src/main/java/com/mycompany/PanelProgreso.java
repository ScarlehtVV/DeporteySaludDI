package com.mycompany;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.time.format.DateTimeFormatter;
import java.util.List;

public class PanelProgreso extends JPanel {
    
    private DefaultTableModel modeloTabla;
    private JTable tablaEntrenamientos;
    private JLabel lblEstadisticas;
    
    public PanelProgreso() {
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        JLabel titulo = new JLabel("Mi Progreso de Entrenamientos");
        titulo.setFont(new Font("Arial", Font.BOLD, 20));
        titulo.setHorizontalAlignment(SwingConstants.CENTER);
        add(titulo, BorderLayout.NORTH);
        
        JPanel panelCentral = new JPanel(new BorderLayout(10, 10));
        
        
        String[] columnas = {"Fecha", "Hora", "Tipo", "Nivel", "Duración (min)"};
        modeloTabla = new DefaultTableModel(columnas, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        
        tablaEntrenamientos = new JTable(modeloTabla);
        tablaEntrenamientos.setRowHeight(25);
        tablaEntrenamientos.getTableHeader().setFont(new Font("Arial", Font.BOLD, 12));
        
        JScrollPane scrollTabla = new JScrollPane(tablaEntrenamientos);
        panelCentral.add(scrollTabla, BorderLayout.CENTER);
        
        add(panelCentral, BorderLayout.CENTER);
        
        JPanel panelEstadisticas = new JPanel(new GridLayout(0, 1, 5, 5));
        panelEstadisticas.setBorder(BorderFactory.createTitledBorder("Estadísticas"));
        
        lblEstadisticas = new JLabel();
        lblEstadisticas.setFont(new Font("Arial", Font.PLAIN, 12));
        panelEstadisticas.add(lblEstadisticas);
        
        add(panelEstadisticas, BorderLayout.SOUTH);
        
        JButton btnActualizar = new JButton("Actualizar Progreso");
        btnActualizar.addActionListener(e -> cargarDatos());
        
        JPanel panelBoton = new JPanel();
        panelBoton.add(btnActualizar);
        panelEstadisticas.add(panelBoton);
        
        
        cargarDatos();
    }
    
    private void cargarDatos() {
        GestorUsuarios gestor = GestorUsuarios.getInstancia();
        Usuario usuario = gestor.getUsuarioActual();
        
        
        modeloTabla.setRowCount(0);
        
        if (usuario == null) {
            lblEstadisticas.setText("<html>No hay usuario logueado</html>");
            return;
        }
        
        List<Usuario.EntrenamientoRealizado> entrenamientos = usuario.getHistorialEntrenamientos();
        
        if (entrenamientos.isEmpty()) {
            lblEstadisticas.setText("<html>Aún no has completado ningún entrenamiento.<br>" +
                                   "¡Comienza tu primera sesión en la sección Entrenamientos!</html>");
            return;
        }
        
        
        DateTimeFormatter formatoFecha = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        DateTimeFormatter formatoHora = DateTimeFormatter.ofPattern("HH:mm");
        
        for (int i = entrenamientos.size() - 1; i >= 0; i--) {
            Usuario.EntrenamientoRealizado ent = entrenamientos.get(i);
            Object[] fila = {
                ent.getFechaHora().format(formatoFecha),
                ent.getFechaHora().format(formatoHora),
                ent.getTipoEntrenamiento(),
                ent.getNivel(),
                ent.getDuracionMinutos()
            };
            modeloTabla.addRow(fila);
        }
        
     
        calcularEstadisticas(entrenamientos);
    }
    
    private void calcularEstadisticas(List<Usuario.EntrenamientoRealizado> entrenamientos) {
        int totalEntrenamientos = entrenamientos.size();
        int totalMinutos = 0;
        int cardio = 0, fuerza = 0, yoga = 0, hiit = 0;
        int principiante = 0, normal = 0, avanzado = 0;
        
        for (Usuario.EntrenamientoRealizado ent : entrenamientos) {
            totalMinutos += ent.getDuracionMinutos();
            
            switch (ent.getTipoEntrenamiento()) {
                case "Cardio": cardio++; break;
                case "Fuerza": fuerza++; break;
                case "Yoga": yoga++; break;
                case "HIIT": hiit++; break;
            }
            
            switch (ent.getNivel()) {
                case "Principiante": principiante++; break;
                case "Normal": normal++; break;
                case "Avanzado": avanzado++; break;
            }
        }
        
        double promedioMinutos = (double) totalMinutos / totalEntrenamientos;
        
        String estadisticas = String.format(
            "<html><b>Resumen General:</b><br>" +
            "Total de entrenamientos: %d<br>" +
            "Tiempo total: %d minutos (%.1f horas)<br>" +
            "Promedio por sesión: %.1f minutos<br><br>" +
            "<b>Por Tipo:</b><br>" +
            "Cardio: %d | Fuerza: %d | Yoga: %d | HIIT: %d<br><br>" +
            "<b>Por Nivel:</b><br>" +
            "Principiante: %d | Normal: %d | Avanzado: %d</html>",
            totalEntrenamientos, totalMinutos, totalMinutos / 60.0, promedioMinutos,
            cardio, fuerza, yoga, hiit,
            principiante, normal, avanzado
        );
        
        lblEstadisticas.setText(estadisticas);
    }
}
