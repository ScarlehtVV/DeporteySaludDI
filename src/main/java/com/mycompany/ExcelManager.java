package com.mycompany;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.ss.util.CellRangeAddress;
import org.apache.poi.xssf.usermodel.*;
import org.apache.poi.util.IOUtils;

import java.io.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

public class ExcelManager {
    
    private static final String CARPETA_EXPORTS = "exports";
    
    public ExcelManager() {
        File carpeta = new File(CARPETA_EXPORTS);
        if (!carpeta.exists()) {
            carpeta.mkdirs();
        }
    }
    
    private String generarNombreArchivo(Usuario usuario) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd_HH-mm-ss");
        String timestamp = LocalDateTime.now().format(formatter);
        String nombreUsuario = usuario.getUsername().replaceAll("[^a-zA-Z0-9]", "_");
        return CARPETA_EXPORTS + File.separator + nombreUsuario + "_" + timestamp + ".xlsx";
    }
    
    private boolean archivoExiste(String nombreArchivo) {
        File archivo = new File(nombreArchivo);
        return archivo.exists();
    }
    
    private XSSFWorkbook abrirOCrearLibro(String nombreArchivo) throws IOException {
        if (archivoExiste(nombreArchivo)) {
            FileInputStream fis = new FileInputStream(nombreArchivo);
            XSSFWorkbook workbook = new XSSFWorkbook(fis);
            fis.close();
            return workbook;
        } else {
            return new XSSFWorkbook();
        }
    }
    
    private XSSFSheet obtenerOCrearHoja(XSSFWorkbook workbook, String nombreHoja) {
        XSSFSheet sheet = workbook.getSheet(nombreHoja);
        if (sheet == null) {
            sheet = workbook.createSheet(nombreHoja);
        }
        return sheet;
    }
    
    public String exportarDatosUsuario(Usuario usuario) {
        String nombreArchivo = generarNombreArchivo(usuario);
        
        try {
            XSSFWorkbook workbook = new XSSFWorkbook();
            
            crearHojaPerfil(workbook, usuario);
            
            crearHojaEntrenamientos(workbook, usuario);
            
            crearHojaMediciones(workbook, usuario);
            
            FileOutputStream archivo = new FileOutputStream(nombreArchivo);
            workbook.write(archivo);
            archivo.close();
            workbook.close();
            
            System.out.println("Datos exportados exitosamente a " + nombreArchivo);
            return nombreArchivo;
            
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }
    }
    
    private void crearHojaPerfil(XSSFWorkbook workbook, Usuario usuario) {
        XSSFSheet sheet = obtenerOCrearHoja(workbook, "Perfil");
        
        int lastRow = sheet.getLastRowNum();
        for (int i = 0; i <= lastRow; i++) {
            Row row = sheet.getRow(i);
            if (row != null) {
                sheet.removeRow(row);
            }
        }
        
        CellStyle estiloTitulo = crearEstiloTitulo(workbook);
        CellStyle estiloEncabezado = crearEstiloEncabezado(workbook);
        CellStyle estiloDatos = crearEstiloDatos(workbook);
        
        Row filaTitulo = sheet.createRow(0);
        filaTitulo.setHeightInPoints(30);
        Cell celdaTitulo = filaTitulo.createCell(0);
        celdaTitulo.setCellValue("PERFIL DE USUARIO - APP SALUD");
        celdaTitulo.setCellStyle(estiloTitulo);
        
        sheet.addMergedRegion(new CellRangeAddress(0, 0, 0, 3));
        
        sheet.createRow(1);
        
        int filaActual = 2;
        
        crearFilaDatos(sheet, filaActual++, "Nombre de Usuario:", usuario.getUsername(), 
                      estiloEncabezado, estiloDatos);
        crearFilaDatos(sheet, filaActual++, "Nombre Completo:", usuario.getNombre(), 
                      estiloEncabezado, estiloDatos);
        crearFilaDatos(sheet, filaActual++, "Edad:", String.valueOf(usuario.getEdad()), 
                      estiloEncabezado, estiloDatos);
        crearFilaDatos(sheet, filaActual++, "Género:", usuario.getGenero(), 
                      estiloEncabezado, estiloDatos);
        crearFilaDatos(sheet, filaActual++, "Altura (m):", String.format("%.2f", usuario.getAltura()), 
                      estiloEncabezado, estiloDatos);
        crearFilaDatos(sheet, filaActual++, "Peso (kg):", String.format("%.2f", usuario.getPeso()), 
                      estiloEncabezado, estiloDatos);
        crearFilaDatos(sheet, filaActual++, "Nivel de Actividad:", usuario.getNivelActividad(), 
                      estiloEncabezado, estiloDatos);
        crearFilaDatos(sheet, filaActual++, "Objetivo:", usuario.getObjetivo(), 
                      estiloEncabezado, estiloDatos);
        
        if (usuario.getAltura() > 0 && usuario.getPeso() > 0) {
            double imc = usuario.getPeso() / (usuario.getAltura() * usuario.getAltura());
            crearFilaDatos(sheet, filaActual++, "IMC Actual:", String.format("%.2f", imc), 
                          estiloEncabezado, estiloDatos);
        }
        
        sheet.setColumnWidth(0, 25 * 256);
        sheet.setColumnWidth(1, 30 * 256);
        sheet.autoSizeColumn(2);
        sheet.autoSizeColumn(3);
    }
    
    private void crearHojaEntrenamientos(XSSFWorkbook workbook, Usuario usuario) {
        XSSFSheet sheet = obtenerOCrearHoja(workbook, "Entrenamientos");
        
        int lastRow = sheet.getLastRowNum();
        for (int i = 0; i <= lastRow; i++) {
            Row row = sheet.getRow(i);
            if (row != null) {
                sheet.removeRow(row);
            }
        }
        
        CellStyle estiloTitulo = crearEstiloTitulo(workbook);
        CellStyle estiloEncabezado = crearEstiloEncabezado(workbook);
        CellStyle estiloDatos = crearEstiloDatos(workbook);
        CellStyle estiloFecha = crearEstiloFecha(workbook);
        
        Row filaTitulo = sheet.createRow(0);
        filaTitulo.setHeightInPoints(30);
        Cell celdaTitulo = filaTitulo.createCell(0);
        celdaTitulo.setCellValue("HISTORIAL DE ENTRENAMIENTOS");
        celdaTitulo.setCellStyle(estiloTitulo);
        sheet.addMergedRegion(new CellRangeAddress(0, 0, 0, 5));
        
        sheet.createRow(1);
        
        Row filaEncabezados = sheet.createRow(2);
        String[] encabezados = {"Fecha", "Hora", "Tipo", "Nivel", "Duración (min)", "Ejercicios"};
        for (int i = 0; i < encabezados.length; i++) {
            Cell celda = filaEncabezados.createCell(i);
            celda.setCellValue(encabezados[i]);
            celda.setCellStyle(estiloEncabezado);
        }
        
        List<Usuario.EntrenamientoRealizado> entrenamientos = usuario.getHistorialEntrenamientos();
        DateTimeFormatter formatoFecha = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        DateTimeFormatter formatoHora = DateTimeFormatter.ofPattern("HH:mm");
        
        int filaActual = 3;
        for (Usuario.EntrenamientoRealizado ent : entrenamientos) {
            Row fila = sheet.createRow(filaActual++);
            
            Cell celdaFecha = fila.createCell(0);
            celdaFecha.setCellValue(ent.getFechaHora().format(formatoFecha));
            celdaFecha.setCellStyle(estiloFecha);
            
            Cell celdaHora = fila.createCell(1);
            celdaHora.setCellValue(ent.getFechaHora().format(formatoHora));
            celdaHora.setCellStyle(estiloDatos);
            
            Cell celdaTipo = fila.createCell(2);
            celdaTipo.setCellValue(ent.getTipoEntrenamiento());
            celdaTipo.setCellStyle(estiloDatos);
            
            Cell celdaNivel = fila.createCell(3);
            celdaNivel.setCellValue(ent.getNivel());
            celdaNivel.setCellStyle(estiloDatos);
            
            Cell celdaDuracion = fila.createCell(4);
            celdaDuracion.setCellValue(ent.getDuracionMinutos());
            celdaDuracion.setCellStyle(estiloDatos);
            
            Cell celdaEjercicios = fila.createCell(5);
            celdaEjercicios.setCellValue(ent.getEjerciciosRealizados());
            celdaEjercicios.setCellStyle(estiloDatos);
        }
        
        if (!entrenamientos.isEmpty()) {
            filaActual++;
            Row filaEstadisticas = sheet.createRow(filaActual++);
            Cell celdaEst = filaEstadisticas.createCell(0);
            celdaEst.setCellValue("ESTADÍSTICAS");
            celdaEst.setCellStyle(estiloEncabezado);
            sheet.addMergedRegion(new CellRangeAddress(filaActual - 1, filaActual - 1, 0, 2));
            
            int totalMinutos = entrenamientos.stream()
                    .mapToInt(Usuario.EntrenamientoRealizado::getDuracionMinutos)
                    .sum();
            
            crearFilaDatos(sheet, filaActual++, "Total Entrenamientos:", 
                          String.valueOf(entrenamientos.size()), estiloEncabezado, estiloDatos);
            crearFilaDatos(sheet, filaActual++, "Total Minutos:", 
                          String.valueOf(totalMinutos), estiloEncabezado, estiloDatos);
            crearFilaDatos(sheet, filaActual++, "Promedio por Sesión:", 
                          String.format("%.1f min", (double) totalMinutos / entrenamientos.size()), 
                          estiloEncabezado, estiloDatos);
        }
        
        for (int i = 0; i < encabezados.length; i++) {
            sheet.autoSizeColumn(i);
        }
    }
    
    private void crearHojaMediciones(XSSFWorkbook workbook, Usuario usuario) {
        XSSFSheet sheet = obtenerOCrearHoja(workbook, "Mediciones");
        
        int lastRow = sheet.getLastRowNum();
        for (int i = 0; i <= lastRow; i++) {
            Row row = sheet.getRow(i);
            if (row != null) {
                sheet.removeRow(row);
            }
        }
        
        CellStyle estiloTitulo = crearEstiloTitulo(workbook);
        CellStyle estiloEncabezado = crearEstiloEncabezado(workbook);
        CellStyle estiloDatos = crearEstiloDatos(workbook);
        CellStyle estiloFecha = crearEstiloFecha(workbook);
        
        Row filaTitulo = sheet.createRow(0);
        filaTitulo.setHeightInPoints(30);
        Cell celdaTitulo = filaTitulo.createCell(0);
        celdaTitulo.setCellValue("HISTORIAL DE MEDICIONES");
        celdaTitulo.setCellStyle(estiloTitulo);
        sheet.addMergedRegion(new CellRangeAddress(0, 0, 0, 4));
        
        sheet.createRow(1);
        
        Row filaEncabezados = sheet.createRow(2);
        String[] encabezados = {"Fecha", "Peso (kg)", "IMC", "Grasa Corporal (%)", "Notas"};
        for (int i = 0; i < encabezados.length; i++) {
            Cell celda = filaEncabezados.createCell(i);
            celda.setCellValue(encabezados[i]);
            celda.setCellStyle(estiloEncabezado);
        }
        
        List<Usuario.MedicionHistorial> mediciones = usuario.getHistorialMediciones();
        DateTimeFormatter formatoFecha = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        
        int filaActual = 3;
        for (Usuario.MedicionHistorial med : mediciones) {
            Row fila = sheet.createRow(filaActual++);
            
            Cell celdaFecha = fila.createCell(0);
            celdaFecha.setCellValue(med.getFecha().format(formatoFecha));
            celdaFecha.setCellStyle(estiloFecha);
            
            Cell celdaPeso = fila.createCell(1);
            celdaPeso.setCellValue(med.getPeso());
            celdaPeso.setCellStyle(estiloDatos);
            
            Cell celdaIMC = fila.createCell(2);
            celdaIMC.setCellValue(med.getImc());
            celdaIMC.setCellStyle(estiloDatos);
            
            Cell celdaGrasa = fila.createCell(3);
            celdaGrasa.setCellValue(med.getGrasaCorporal());
            celdaGrasa.setCellStyle(estiloDatos);
            
            Cell celdaNotas = fila.createCell(4);
            celdaNotas.setCellValue(med.getNotas() != null ? med.getNotas() : "");
            celdaNotas.setCellStyle(estiloDatos);
        }
        
        for (int i = 0; i < encabezados.length; i++) {
            sheet.autoSizeColumn(i);
        }
    }
    
    public void insertarLogo(String nombreArchivo, String rutaImagen, String nombreHoja) {
        try {
            XSSFWorkbook workbook = abrirOCrearLibro(nombreArchivo);
            XSSFSheet sheet = obtenerOCrearHoja(workbook, nombreHoja);
            
            InputStream is = new FileInputStream(rutaImagen);
            byte[] bytes = IOUtils.toByteArray(is);
            int pictureIdx = workbook.addPicture(bytes, Workbook.PICTURE_TYPE_PNG);
            is.close();
            
            XSSFDrawing drawing = sheet.createDrawingPatriarch();
            XSSFClientAnchor anchor = new XSSFClientAnchor();
            
            anchor.setCol1(4);
            anchor.setRow1(1);
            anchor.setCol2(6);
            anchor.setRow2(5);
            
            XSSFPicture picture = drawing.createPicture(anchor, pictureIdx);
            
            FileOutputStream archivo = new FileOutputStream(nombreArchivo);
            workbook.write(archivo);
            archivo.close();
            workbook.close();
            
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    
    public void insertarFila(String nombreArchivo, String nombreHoja, int indice, int cantidad) {
        try {
            XSSFWorkbook workbook = abrirOCrearLibro(nombreArchivo);
            XSSFSheet sheet = obtenerOCrearHoja(workbook, nombreHoja);
            
            int ultimaFila = sheet.getLastRowNum();
            if (indice <= ultimaFila) {
                sheet.shiftRows(indice, ultimaFila, cantidad);
            }
            
            for (int i = 0; i < cantidad; i++) {
                sheet.createRow(indice + i);
            }
            
            FileOutputStream archivo = new FileOutputStream(nombreArchivo);
            workbook.write(archivo);
            archivo.close();
            workbook.close();
            
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    
    public void leerDatos(String nombreArchivo, String nombreHoja) {
        try {
            if (!archivoExiste(nombreArchivo)) {
                System.out.println("El archivo no existe: " + nombreArchivo);
                return;
            }
            
            FileInputStream fis = new FileInputStream(nombreArchivo);
            XSSFWorkbook workbook = new XSSFWorkbook(fis);
            XSSFSheet sheet = workbook.getSheet(nombreHoja);
            
            if (sheet == null) {
                System.out.println("La hoja no existe: " + nombreHoja);
                workbook.close();
                fis.close();
                return;
            }
            
            System.out.println("-----Datos de la hoja: " + nombreHoja + " -----");
            
            for (Row fila : sheet) {
                for (Cell celda : fila) {
                    switch (celda.getCellType()) {
                        case STRING:
                            System.out.print(celda.getStringCellValue() + "\t");
                            break;
                        case NUMERIC:
                            if (DateUtil.isCellDateFormatted(celda)) {
                                System.out.print(celda.getDateCellValue() + "\t");
                            } else {
                                System.out.print(celda.getNumericCellValue() + "\t");
                            }
                            break;
                        case BOOLEAN:
                            System.out.print(celda.getBooleanCellValue() + "\t");
                            break;
                        case FORMULA:
                            System.out.print(celda.getCellFormula() + "\t");
                            break;
                        default:
                            System.out.print(" \t");
                    }
                }
                System.out.println();
            }
            
            workbook.close();
            fis.close();
            
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    
    private CellStyle crearEstiloTitulo(XSSFWorkbook workbook) {
        CellStyle estilo = workbook.createCellStyle();
        Font fuente = workbook.createFont();
        fuente.setBold(true);
        fuente.setFontHeightInPoints((short) 16);
        fuente.setColor(IndexedColors.WHITE.getIndex());
        estilo.setFont(fuente);
        estilo.setFillForegroundColor(IndexedColors.DARK_BLUE.getIndex());
        estilo.setFillPattern(FillPatternType.SOLID_FOREGROUND);
        estilo.setAlignment(HorizontalAlignment.CENTER);
        estilo.setVerticalAlignment(VerticalAlignment.CENTER);
        estilo.setBorderBottom(BorderStyle.THIN);
        estilo.setBorderTop(BorderStyle.THIN);
        estilo.setBorderLeft(BorderStyle.THIN);
        estilo.setBorderRight(BorderStyle.THIN);
        return estilo;
    }
    
    private CellStyle crearEstiloEncabezado(XSSFWorkbook workbook) {
        CellStyle estilo = workbook.createCellStyle();
        Font fuente = workbook.createFont();
        fuente.setBold(true);
        fuente.setFontHeightInPoints((short) 11);
        estilo.setFont(fuente);
        estilo.setFillForegroundColor(IndexedColors.LIGHT_BLUE.getIndex());
        estilo.setFillPattern(FillPatternType.SOLID_FOREGROUND);
        estilo.setBorderBottom(BorderStyle.THIN);
        estilo.setBorderTop(BorderStyle.THIN);
        estilo.setBorderLeft(BorderStyle.THIN);
        estilo.setBorderRight(BorderStyle.THIN);
        return estilo;
    }
    
    private CellStyle crearEstiloDatos(XSSFWorkbook workbook) {
        CellStyle estilo = workbook.createCellStyle();
        estilo.setBorderBottom(BorderStyle.THIN);
        estilo.setBorderTop(BorderStyle.THIN);
        estilo.setBorderLeft(BorderStyle.THIN);
        estilo.setBorderRight(BorderStyle.THIN);
        estilo.setWrapText(true);
        return estilo;
    }
    
    private CellStyle crearEstiloFecha(XSSFWorkbook workbook) {
        CellStyle estilo = crearEstiloDatos(workbook);
        DataFormat formato = workbook.createDataFormat();
        estilo.setDataFormat(formato.getFormat("dd/mm/yyyy"));
        return estilo;
    }
    
    private void crearFilaDatos(XSSFSheet sheet, int numeroFila, String etiqueta, 
                               String valor, CellStyle estiloEtiqueta, CellStyle estiloDatos) {
        Row fila = sheet.createRow(numeroFila);
        
        Cell celdaEtiqueta = fila.createCell(0);
        celdaEtiqueta.setCellValue(etiqueta);
        celdaEtiqueta.setCellStyle(estiloEtiqueta);
        
        Cell celdaValor = fila.createCell(1);
        celdaValor.setCellValue(valor);
        celdaValor.setCellStyle(estiloDatos);
    }
}
