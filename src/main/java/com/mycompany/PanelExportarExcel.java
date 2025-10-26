package com.mycompany;

import javax.swing.*;
import java.awt.*;
import java.io.File;

public class PanelExportarExcel extends JPanel {
    
    private ExcelManager excelManager;
    private String ultimoArchivoExportado = null;
    
    public PanelExportarExcel() {
        excelManager = new ExcelManager();
        setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(15, 15, 15, 15);
        
        
        JLabel titulo = new JLabel("Exportar Datos a Excel");
        titulo.setFont(new Font("Arial", Font.BOLD, 24));
        gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 2;
        add(titulo, gbc);
        
        JLabel descripcion = new JLabel("<html><center>Exporta todos tus datos de salud, " );
        descripcion.setFont(new Font("Arial", Font.PLAIN, 12));
        descripcion.setForeground(Color.GRAY);
        gbc.gridy = 1;
        add(descripcion, gbc);
        
       
        JPanel panelBotones = new JPanel(new GridLayout(5, 1, 10, 10));
        panelBotones.setBorder(BorderFactory.createEmptyBorder(20, 0, 20, 0));
        
        
        JButton btnExportarTodo = new JButton(" Exportar Todos los Datos");
        btnExportarTodo.setFont(new Font("Arial", Font.BOLD, 14));
        btnExportarTodo.setBackground(new Color(76, 175, 80));
        btnExportarTodo.setForeground(Color.WHITE);
        btnExportarTodo.setFocusPainted(false);
        btnExportarTodo.setPreferredSize(new Dimension(300, 50));
        
        
        JButton btnLeerDatos = new JButton(" Leer Datos del Excel");
        btnLeerDatos.setFont(new Font("Arial", Font.PLAIN, 14));
        btnLeerDatos.setPreferredSize(new Dimension(300, 40));
        
        JButton btnAbrirArchivo = new JButton("Abrir Último Archivo Excel");
        btnAbrirArchivo.setFont(new Font("Arial", Font.PLAIN, 14));
        btnAbrirArchivo.setPreferredSize(new Dimension(300, 40));
        
        JButton btnAbrirCarpeta = new JButton("Abrir Carpeta de Exportaciones");
        btnAbrirCarpeta.setFont(new Font("Arial", Font.PLAIN, 14));
        btnAbrirCarpeta.setPreferredSize(new Dimension(300, 40));
        
       
        JButton btnAgregarImagen = new JButton(" Agregar Imagen al Excel");
        btnAgregarImagen.setFont(new Font("Arial", Font.PLAIN, 14));
        btnAgregarImagen.setPreferredSize(new Dimension(300, 40));
        
        panelBotones.add(btnExportarTodo);
        panelBotones.add(btnLeerDatos);
        panelBotones.add(btnAbrirArchivo);
        panelBotones.add(btnAbrirCarpeta);
        panelBotones.add(btnAgregarImagen);
        
        gbc.gridy = 2; gbc.gridwidth = 2;
        add(panelBotones, gbc);
        
        
        JTextArea areaMensajes = new JTextArea(8, 40);
        areaMensajes.setEditable(false);
        areaMensajes.setFont(new Font("Monospaced", Font.PLAIN, 11));
        areaMensajes.setBorder(BorderFactory.createLineBorder(Color.GRAY));
        JScrollPane scrollMensajes = new JScrollPane(areaMensajes);
        
        gbc.gridy = 3;
        gbc.fill = GridBagConstraints.BOTH;
        gbc.weightx = 1;
        gbc.weighty = 1;
        add(scrollMensajes, gbc);
        
        
        btnExportarTodo.addActionListener(e -> {
            GestorUsuarios gestor = GestorUsuarios.getInstancia();
            Usuario usuario = gestor.getUsuarioActual();
            
            if (usuario == null) {
                JOptionPane.showMessageDialog(this,
                        "Debe iniciar sesión para exportar datos",
                        "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            try {
                areaMensajes.setText("Exportando datos...\n");
                String nombreArchivo = excelManager.exportarDatosUsuario(usuario);
                
                if (nombreArchivo != null) {
                    ultimoArchivoExportado = nombreArchivo;
                    areaMensajes.append("✓ Datos exportados exitosamente\n");
                    areaMensajes.append("✓ Archivo: " + nombreArchivo + "\n");
                    areaMensajes.append("✓ Hojas creadas: Perfil, Entrenamientos, Mediciones\n");
                    areaMensajes.append("✓ Puedes exportar nuevamente cuando quieras\n");
                    
                    JOptionPane.showMessageDialog(this,
                            "Datos exportados exitosamente a:\n" + nombreArchivo,
                            "Éxito", JOptionPane.INFORMATION_MESSAGE);
                } else {
                    areaMensajes.append("✗ Error al exportar datos\n");
                    JOptionPane.showMessageDialog(this,
                            "Error al exportar datos",
                            "Error", JOptionPane.ERROR_MESSAGE);
                }
            } catch (Exception ex) {
                areaMensajes.append("Error al exportar: " + ex.getMessage() + "\n");
                JOptionPane.showMessageDialog(this,
                        "Error al exportar datos: " + ex.getMessage(),
                        "Error", JOptionPane.ERROR_MESSAGE);
            }
        });
        
        btnLeerDatos.addActionListener(e -> {
            File carpetaExports = new File("exports");
            if (!carpetaExports.exists() || carpetaExports.listFiles() == null || 
                carpetaExports.listFiles().length == 0) {
                JOptionPane.showMessageDialog(this,
                        "No hay archivos exportados aún.",
                        "Sin archivos", JOptionPane.WARNING_MESSAGE);
                return;
            }
            
            File[] archivos = carpetaExports.listFiles((dir, name) -> name.endsWith(".xlsx"));
            if (archivos == null || archivos.length == 0) {
                JOptionPane.showMessageDialog(this,
                        "No hay archivos Excel en la carpeta de exportaciones.",
                        "Sin archivos", JOptionPane.WARNING_MESSAGE);
                return;
            }
            
            String[] nombresArchivos = new String[archivos.length];
            for (int i = 0; i < archivos.length; i++) {
                nombresArchivos[i] = archivos[i].getName();
            }
            
            String archivoSeleccionado = (String) JOptionPane.showInputDialog(
                    this,
                    "Seleccione el archivo a leer:",
                    "Seleccionar Archivo",
                    JOptionPane.QUESTION_MESSAGE,
                    null,
                    nombresArchivos,
                    nombresArchivos[nombresArchivos.length - 1]
            );
            
            if (archivoSeleccionado != null) {
                String[] opciones = {"Perfil", "Entrenamientos", "Mediciones"};
                String hoja = (String) JOptionPane.showInputDialog(
                        this,
                        "Seleccione la hoja a leer:",
                        "Leer Datos",
                        JOptionPane.QUESTION_MESSAGE,
                        null,
                        opciones,
                        opciones[0]
                );
                
                if (hoja != null) {
                    areaMensajes.setText("Leyendo archivo: " + archivoSeleccionado + "\n");
                    areaMensajes.append("Hoja: " + hoja + "\n");
                    areaMensajes.append("=====================================\n");
                    
                    java.io.PrintStream originalOut = System.out;
                    java.io.ByteArrayOutputStream baos = new java.io.ByteArrayOutputStream();
                    System.setOut(new java.io.PrintStream(baos));
                    
                    excelManager.leerDatos("exports" + File.separator + archivoSeleccionado, hoja);
                    
                    System.setOut(originalOut);
                    areaMensajes.append(baos.toString());
                }
            }
        });
        
        btnAbrirArchivo.addActionListener(e -> {
            try {
                if (ultimoArchivoExportado != null) {
                    File archivo = new File(ultimoArchivoExportado);
                    if (archivo.exists()) {
                        Desktop.getDesktop().open(archivo);
                        areaMensajes.setText("Abriendo archivo: " + ultimoArchivoExportado + "\n");
                    } else {
                        JOptionPane.showMessageDialog(this,
                                "El último archivo exportado ya no existe.",
                                "Archivo no encontrado", JOptionPane.WARNING_MESSAGE);
                    }
                } else {
                    JOptionPane.showMessageDialog(this,
                            "No se ha exportado ningún archivo aún.\nPrimero debe exportar los datos.",
                            "Sin archivo", JOptionPane.WARNING_MESSAGE);
                }
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this,
                        "Error al abrir el archivo: " + ex.getMessage(),
                        "Error", JOptionPane.ERROR_MESSAGE);
            }
        });
        
        btnAbrirCarpeta.addActionListener(e -> {
            try {
                File carpeta = new File("exports");
                if (carpeta.exists()) {
                    Desktop.getDesktop().open(carpeta);
                    areaMensajes.setText("Abriendo carpeta de exportaciones...\n");
                } else {
                    JOptionPane.showMessageDialog(this,
                            "La carpeta de exportaciones no existe aún.\nPrimero debe exportar datos.",
                            "Carpeta no encontrada", JOptionPane.WARNING_MESSAGE);
                }
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this,
                        "Error al abrir la carpeta: " + ex.getMessage(),
                        "Error", JOptionPane.ERROR_MESSAGE);
            }
        });
        
        btnAgregarImagen.addActionListener(e -> {
            // Verificar que existan archivos exportados
            File carpetaExports = new File("exports");
            if (!carpetaExports.exists() || carpetaExports.listFiles() == null || 
                carpetaExports.listFiles().length == 0) {
                JOptionPane.showMessageDialog(this,
                        "No hay archivos exportados. Primero debe exportar datos.",
                        "Sin archivos", JOptionPane.WARNING_MESSAGE);
                return;
            }
            
            
            File[] archivos = carpetaExports.listFiles((dir, name) -> name.endsWith(".xlsx"));
            if (archivos == null || archivos.length == 0) {
                JOptionPane.showMessageDialog(this,
                        "No hay archivos Excel en la carpeta de exportaciones.",
                        "Sin archivos", JOptionPane.WARNING_MESSAGE);
                return;
            }
            
            String[] nombresArchivos = new String[archivos.length];
            for (int i = 0; i < archivos.length; i++) {
                nombresArchivos[i] = archivos[i].getName();
            }
            
            String archivoSeleccionado = (String) JOptionPane.showInputDialog(
                    this,
                    "Seleccione el archivo Excel donde agregar la imagen:",
                    "Seleccionar Archivo",
                    JOptionPane.QUESTION_MESSAGE,
                    null,
                    nombresArchivos,
                    nombresArchivos[nombresArchivos.length - 1]
            );
            
            if (archivoSeleccionado == null) return;
            
            
            String[] hojas = {"Perfil", "Entrenamientos", "Mediciones"};
            String hojaSeleccionada = (String) JOptionPane.showInputDialog(
                    this,
                    "Seleccione la hoja donde insertar la imagen:",
                    "Seleccionar Hoja",
                    JOptionPane.QUESTION_MESSAGE,
                    null,
                    hojas,
                    hojas[0]
            );
            
            if (hojaSeleccionada == null) return;
            
           
            JFileChooser fileChooser = new JFileChooser();
            fileChooser.setDialogTitle("Seleccionar Imagen");
            fileChooser.setFileFilter(new javax.swing.filechooser.FileFilter() {
                @Override
                public boolean accept(File f) {
                    if (f.isDirectory()) return true;
                    String nombre = f.getName().toLowerCase();
                    return nombre.endsWith(".png") || nombre.endsWith(".jpg") || 
                           nombre.endsWith(".jpeg") || nombre.endsWith(".gif");
                }
                
                @Override
                public String getDescription() {
                    return "Imágenes (*.png, *.jpg, *.jpeg, *.gif)";
                }
            });
            
            int resultado = fileChooser.showOpenDialog(this);
            if (resultado == JFileChooser.APPROVE_OPTION) {
                File imagenSeleccionada = fileChooser.getSelectedFile();
                
                try {
                    String rutaCompleta = "exports" + File.separator + archivoSeleccionado;
                    excelManager.insertarLogo(rutaCompleta, imagenSeleccionada.getAbsolutePath(), 
                                            hojaSeleccionada);
                    
                    areaMensajes.setText(" Imagen agregada exitosamente\n");
                    areaMensajes.append("Archivo: " + archivoSeleccionado + "\n");
                    areaMensajes.append("Hoja: " + hojaSeleccionada + "\n");
                    areaMensajes.append("Imagen: " + imagenSeleccionada.getName() + "\n");
                    
                    JOptionPane.showMessageDialog(this,
                            "Imagen agregada exitosamente al Excel",
                            "Éxito", JOptionPane.INFORMATION_MESSAGE);
                    
                } catch (Exception ex) {
                    areaMensajes.append("Error al agregar imagen: " + ex.getMessage() + "\n");
                    JOptionPane.showMessageDialog(this,
                            "Error al agregar imagen: " + ex.getMessage(),
                            "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });
    }
}
