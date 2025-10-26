package com.mycompany;

import javax.swing.*;
import java.awt.*;
import java.time.LocalDate;

public class PanelIMC extends JPanel {

    private DefaultListModel<String> historialModel;

    public PanelIMC() {
        setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();

        
        JLabel lblPeso = new JLabel("Peso (kg):");
        JTextField txtPeso = new JTextField(5);

        JLabel lblAltura = new JLabel("Altura (m):");
        JTextField txtAltura = new JTextField(5);

        JLabel lblEdad = new JLabel("Edad:");
        JSpinner spnEdad = new JSpinner(new SpinnerNumberModel(18, 1, 120, 1));

        JLabel lblGenero = new JLabel("Género:");
        JComboBox<String> cbGenero = new JComboBox<>(new String[]{"Masculino", "Femenino"});

        JButton btnCalcular = new JButton("Calcular");
        JButton btnGuardar = new JButton("Guardar Medición");
        btnGuardar.setEnabled(false);
        btnGuardar.setFont(new Font("Arial", Font.BOLD, 12));
        btnGuardar.setBackground(new Color(33, 150, 243));
        btnGuardar.setForeground(Color.WHITE);
        
        JLabel lblResultado = new JLabel("Resultados aparecerán aquí");

        
        historialModel = new DefaultListModel<>();
        JList<String> listaHistorial = new JList<>(historialModel);
        JScrollPane scrollHistorial = new JScrollPane(listaHistorial);
        scrollHistorial.setPreferredSize(new Dimension(300, 150));

        final double[] ultimoPeso = {0};
        final double[] ultimoIMC = {0};
        final double[] ultimaGrasa = {0};

        
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.gridx = 0; gbc.gridy = 0; add(lblPeso, gbc);
        gbc.gridx = 1; add(txtPeso, gbc);

        gbc.gridx = 0; gbc.gridy = 1; add(lblAltura, gbc);
        gbc.gridx = 1; add(txtAltura, gbc);

        gbc.gridx = 0; gbc.gridy = 2; add(lblEdad, gbc);
        gbc.gridx = 1; add(spnEdad, gbc);

        gbc.gridx = 0; gbc.gridy = 3; add(lblGenero, gbc);
        gbc.gridx = 1; add(cbGenero, gbc);

        gbc.gridx = 0; gbc.gridy = 4; gbc.gridwidth = 2; add(btnCalcular, gbc);
        gbc.gridy = 5; add(btnGuardar, gbc);
        gbc.gridy = 6; add(lblResultado, gbc);

        gbc.gridy = 7; add(scrollHistorial, gbc);

        cargarMedicionesGuardadas();

        
        btnCalcular.addActionListener(e -> {
            try {
                double peso = Double.parseDouble(txtPeso.getText());
                double altura = Double.parseDouble(txtAltura.getText());
                int edad = (Integer) spnEdad.getValue();
                String genero = (String) cbGenero.getSelectedItem();

                if (peso <= 0 || altura <= 0) {
                    lblResultado.setText("Peso y altura deben ser positivos.");
                    btnGuardar.setEnabled(false);
                    return;
                }

              
                double imc = peso / (altura * altura);
                String categoria = calcularCategoriaIMC(imc, edad, genero);

               
                double grasa;
                if (genero.equals("Masculino")) {
                    grasa = (1.2 * imc) + (0.23 * edad) - 16.2;
                } else {
                    grasa = (1.2 * imc) + (0.23 * edad) - 5.4;
                }

               
                double tmb;
                if (genero.equals("Masculino")) {
                    tmb = 66 + (13.7 * peso) + (5 * (altura * 100)) - (6.8 * edad);
                } else {
                    tmb = 655 + (9.6 * peso) + (1.8 * (altura * 100)) - (4.7 * edad);
                }
                double caloriasDiarias = tmb * 1.55; // Factor actividad moderada

                
                lblResultado.setText(String.format("<html>IMC: %.2f (%s)<br>Grasa corporal: %.2f%%<br>TMB: %.0f kcal<br>Calorías recomendadas: %.0f kcal</html>",
                        imc, categoria, grasa, tmb, caloriasDiarias));

                ultimoPeso[0] = peso;
                ultimoIMC[0] = imc;
                ultimaGrasa[0] = grasa;
                btnGuardar.setEnabled(true);

                
                String registro = String.format("Peso: %.1f kg, Altura: %.2f m, IMC: %.2f (%s), Grasa: %.2f%%", 
                        peso, altura, imc, categoria, grasa);
                historialModel.addElement(registro);

            } catch (NumberFormatException ex) {
                lblResultado.setText("Datos inválidos.");
                btnGuardar.setEnabled(false);
            }
        });

        btnGuardar.addActionListener(e -> {
            GestorUsuarios gestor = GestorUsuarios.getInstancia();
            Usuario usuario = gestor.getUsuarioActual();
            
            if (usuario == null) {
                JOptionPane.showMessageDialog(this,
                        "Debe iniciar sesión para guardar mediciones",
                        "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
           
            Usuario.MedicionHistorial medicion = new Usuario.MedicionHistorial(
                    LocalDate.now(),
                    ultimoPeso[0],
                    ultimoIMC[0],
                    ultimaGrasa[0]
            );
            
            
            String notas = JOptionPane.showInputDialog(this,
                    "Notas adicionales (opcional):",
                    "Guardar Medición",
                    JOptionPane.QUESTION_MESSAGE);
            
            if (notas != null && !notas.trim().isEmpty()) {
                medicion.setNotas(notas);
            }
            
            usuario.agregarMedicion(medicion);
            gestor.actualizarUsuario();
            
            JOptionPane.showMessageDialog(this,
                    "¡Medición guardada exitosamente!\n" +
                    "Peso: " + String.format("%.1f", ultimoPeso[0]) + " kg\n" +
                    "IMC: " + String.format("%.2f", ultimoIMC[0]) + "\n" +
                    "Grasa: " + String.format("%.2f", ultimaGrasa[0]) + "%",
                    "Éxito", JOptionPane.INFORMATION_MESSAGE);
            
            btnGuardar.setEnabled(false);
            cargarMedicionesGuardadas();
        });
    }

    private void cargarMedicionesGuardadas() {
        GestorUsuarios gestor = GestorUsuarios.getInstancia();
        Usuario usuario = gestor.getUsuarioActual();
        
        if (usuario == null) {
            return;
        }
        
        historialModel.clear();
        
        for (Usuario.MedicionHistorial med : usuario.getHistorialMediciones()) {
            String registro = String.format("%s - Peso: %.1f kg, IMC: %.2f, Grasa: %.2f%%",
                    med.getFecha().toString(),
                    med.getPeso(),
                    med.getImc(),
                    med.getGrasaCorporal());
            if (med.getNotas() != null && !med.getNotas().isEmpty()) {
                registro += " (" + med.getNotas() + ")";
            }
            historialModel.addElement(registro);
        }
    }

    private String calcularCategoriaIMC(double imc, int edad, String genero) {
        if (edad >= 18 && edad <= 64) {
            if (imc < 18.5) return "Bajo peso";
            else if (imc < 25) return "Normal";
            else if (imc < 30) return "Sobrepeso";
            else return "Obesidad";
        } else if (edad > 64) {
            if (imc < 22) return "Bajo peso";
            else if (imc < 27) return "Normal";
            else return "Sobrepeso/Obesidad";
        } else {
            return "Consulta pediatra";
        }
    }
}

