package com.mycompany;

import javax.swing.*;
import java.awt.*;
import java.util.HashMap;
import java.util.Map;

public class PanelEntrenamientos extends JPanel {

    private DefaultListModel<String> modeloLista;
    private Map<String, Map<String, String[]>> rutinasPorNivel;
    private JComboBox<String> comboTipo;
    private JComboBox<String> comboNivel;
    private JSpinner spnDuracion;

    public PanelEntrenamientos() {
        setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);

        inicializarRutinas();

        
        JLabel titulo = new JLabel("Plan de Entrenamientos");
        titulo.setFont(new Font("Arial", Font.BOLD, 20));
        gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 2;
        add(titulo, gbc);

        gbc.gridwidth = 1;
        JLabel lblTipo = new JLabel("Tipo de entrenamiento:");
        gbc.gridx = 0; gbc.gridy = 1;
        add(lblTipo, gbc);

        comboTipo = new JComboBox<>(new String[]{"Cardio", "Fuerza", "Yoga", "HIIT"});
        gbc.gridx = 1;
        add(comboTipo, gbc);

        JLabel lblNivel = new JLabel("Nivel:");
        gbc.gridx = 0; gbc.gridy = 2;
        add(lblNivel, gbc);

        comboNivel = new JComboBox<>(new String[]{"Principiante", "Normal", "Avanzado"});
        gbc.gridx = 1;
        add(comboNivel, gbc);

        JLabel lblDuracion = new JLabel("Duración (minutos):");
        gbc.gridx = 0; gbc.gridy = 3;
        add(lblDuracion, gbc);

        spnDuracion = new JSpinner(new SpinnerNumberModel(30, 5, 120, 5));
        gbc.gridx = 1;
        add(spnDuracion, gbc);

        
        JLabel lblRutina = new JLabel("Rutina sugerida:");
        gbc.gridx = 0; gbc.gridy = 4;
        add(lblRutina, gbc);

        modeloLista = new DefaultListModel<>();
        JList<String> lista = new JList<>(modeloLista);
        JScrollPane scroll = new JScrollPane(lista);
        scroll.setPreferredSize(new Dimension(400, 200));

        gbc.gridx = 0; gbc.gridy = 5;
        gbc.gridwidth = 2;
        gbc.fill = GridBagConstraints.BOTH;
        gbc.weightx = 1; gbc.weighty = 1;
        add(scroll, gbc);

        JButton btnCompletar = new JButton("Completar Entrenamiento");
        btnCompletar.setFont(new Font("Arial", Font.BOLD, 14));
        btnCompletar.setBackground(new Color(76, 175, 80));
        btnCompletar.setForeground(Color.WHITE);
        gbc.gridy = 6;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weighty = 0;
        add(btnCompletar, gbc);

        
        actualizarLista();

        comboTipo.addActionListener(e -> actualizarLista());
        comboNivel.addActionListener(e -> actualizarLista());

        btnCompletar.addActionListener(e -> completarEntrenamiento());
    }

    private void inicializarRutinas() {
        rutinasPorNivel = new HashMap<>();
        
        
        Map<String, String[]> cardio = new HashMap<>();
        cardio.put("Principiante", new String[]{
            "Caminar rápido 15 min",
            "Trotar suave 10 min",
            "Descanso activo 5 min",
            "Estiramientos 5 min"
        });
        cardio.put("Normal", new String[]{
            "Correr 20 min",
            "Bicicleta 15 min",
            "Saltar cuerda 10 min",
            "Enfriamiento 5 min"
        });
        cardio.put("Avanzado", new String[]{
            "Correr intervalos 30 min",
            "Bicicleta alta intensidad 20 min",
            "Saltar cuerda doble 15 min",
            "Sprint final 5 min"
        });
        rutinasPorNivel.put("Cardio", cardio);
        
        
        Map<String, String[]> fuerza = new HashMap<>();
        fuerza.put("Principiante", new String[]{
            "Flexiones de rodillas 2x10",
            "Sentadillas sin peso 2x15",
            "Plancha 2x20s",
            "Descanso entre series 60s"
        });
        fuerza.put("Normal", new String[]{
            "Flexiones 3x15",
            "Sentadillas 3x20",
            "Peso muerto 3x10",
            "Plancha 3x45s"
        });
        fuerza.put("Avanzado", new String[]{
            "Flexiones con palmada 4x15",
            "Sentadillas con salto 4x20",
            "Peso muerto pesado 4x12",
            "Plancha con elevación 4x60s"
        });
        rutinasPorNivel.put("Fuerza", fuerza);
        
        
        Map<String, String[]> yoga = new HashMap<>();
        yoga.put("Principiante", new String[]{
            "Respiración consciente 5 min",
            "Postura del niño 3 min",
            "Gato-vaca 5 repeticiones",
            "Savasana 5 min"
        });
        yoga.put("Normal", new String[]{
            "Saludos al sol 5 min",
            "Postura del árbol 2 min cada lado",
            "Postura del guerrero I y II 3 min",
            "Meditación final 5 min"
        });
        yoga.put("Avanzado", new String[]{
            "Saludos al sol B 10 min",
            "Postura del cuervo 3 min",
            "Postura del guerrero III 3 min",
            "Inversiones 5 min",
            "Meditación profunda 10 min"
        });
        rutinasPorNivel.put("Yoga", yoga);
        
        
        Map<String, String[]> hiit = new HashMap<>();
        hiit.put("Principiante", new String[]{
            "Jumping jacks 3x20s (descanso 40s)",
            "Sentadillas 3x20s (descanso 40s)",
            "Mountain climbers 3x15s (descanso 45s)",
            "Descanso final 2 min"
        });
        hiit.put("Normal", new String[]{
            "Burpees 4x30s (descanso 30s)",
            "Mountain climbers 4x30s (descanso 30s)",
            "Sprints en sitio 4x20s (descanso 40s)",
            "Saltos de tijera 4x30s (descanso 30s)"
        });
        hiit.put("Avanzado", new String[]{
            "Burpees con flexión 5x40s (descanso 20s)",
            "Mountain climbers rápidos 5x40s (descanso 20s)",
            "Sprints máximos 5x30s (descanso 30s)",
            "Box jumps 5x30s (descanso 30s)",
            "Plancha con salto 5x30s (descanso 30s)"
        });
        rutinasPorNivel.put("HIIT", hiit);
    }

    private void actualizarLista() {
        modeloLista.clear();
        String tipo = (String) comboTipo.getSelectedItem();
        String nivel = (String) comboNivel.getSelectedItem();
        
        if (rutinasPorNivel.containsKey(tipo)) {
            Map<String, String[]> niveles = rutinasPorNivel.get(tipo);
            if (niveles.containsKey(nivel)) {
                for (String ejercicio : niveles.get(nivel)) {
                    modeloLista.addElement(ejercicio);
                }
            }
        }
    }

    private void completarEntrenamiento() {
        GestorUsuarios gestor = GestorUsuarios.getInstancia();
        Usuario usuario = gestor.getUsuarioActual();
        
        if (usuario == null) {
            JOptionPane.showMessageDialog(this, 
                "Debe iniciar sesión para guardar entrenamientos", 
                "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        String tipo = (String) comboTipo.getSelectedItem();
        String nivel = (String) comboNivel.getSelectedItem();
        int duracion = (Integer) spnDuracion.getValue();
        
        // Construir lista de ejercicios realizados
        StringBuilder ejercicios = new StringBuilder();
        for (int i = 0; i < modeloLista.getSize(); i++) {
            ejercicios.append(modeloLista.getElementAt(i));
            if (i < modeloLista.getSize() - 1) {
                ejercicios.append("; ");
            }
        }
        
        
        Usuario.EntrenamientoRealizado entrenamiento = 
            new Usuario.EntrenamientoRealizado(tipo, nivel, duracion, ejercicios.toString());
        
        usuario.agregarEntrenamiento(entrenamiento);
        gestor.actualizarUsuario();
        
        JOptionPane.showMessageDialog(this, 
            "¡Entrenamiento completado y guardado!\n" +
            "Tipo: " + tipo + "\n" +
            "Nivel: " + nivel + "\n" +
            "Duración: " + duracion + " minutos", 
            "Éxito", JOptionPane.INFORMATION_MESSAGE);
    }
}

