/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class Usuario implements Serializable {
    private static final long serialVersionUID = 1L;
    
    private String username;
    private String password;
    private String nombre;
    private int edad;
    private String genero;
    private double altura;
    private double peso;
    private String nivelActividad; 
    private String objetivo; 
    private List<MedicionHistorial> historialMediciones;
    private List<EntrenamientoRealizado> historialEntrenamientos;
    
    public Usuario(String username, String password, String nombre) {
        this.username = username;
        this.password = password;
        this.nombre = nombre;
        this.historialMediciones = new ArrayList<>();
        this.historialEntrenamientos = new ArrayList<>();
    }
    
    
    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }
    
    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
    
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    
    public int getEdad() { return edad; }
    public void setEdad(int edad) { this.edad = edad; }
    
    public String getGenero() { return genero; }
    public void setGenero(String genero) { this.genero = genero; }
    
    public double getAltura() { return altura; }
    public void setAltura(double altura) { this.altura = altura; }
    
    public double getPeso() { return peso; }
    public void setPeso(double peso) { this.peso = peso; }
    
    public String getNivelActividad() { return nivelActividad; }
    public void setNivelActividad(String nivelActividad) { this.nivelActividad = nivelActividad; }
    
    public String getObjetivo() { return objetivo; }
    public void setObjetivo(String objetivo) { this.objetivo = objetivo; }
    
    public List<MedicionHistorial> getHistorialMediciones() { return historialMediciones; }
    
    public void agregarMedicion(MedicionHistorial medicion) {
        this.historialMediciones.add(medicion);
    }
    
    public List<EntrenamientoRealizado> getHistorialEntrenamientos() { 
        return historialEntrenamientos; 
    }
    
    public void agregarEntrenamiento(EntrenamientoRealizado entrenamiento) {
        this.historialEntrenamientos.add(entrenamiento);
    }
    
    
    public static class MedicionHistorial implements Serializable {
        private static final long serialVersionUID = 1L;
        private LocalDate fecha;
        private double peso;
        private double imc;
        private double grasaCorporal;
        private String notas;
        
        public MedicionHistorial(LocalDate fecha, double peso, double imc, double grasaCorporal) {
            this.fecha = fecha;
            this.peso = peso;
            this.imc = imc;
            this.grasaCorporal = grasaCorporal;
        }
        
        public LocalDate getFecha() { return fecha; }
        public double getPeso() { return peso; }
        public double getImc() { return imc; }
        public double getGrasaCorporal() { return grasaCorporal; }
        public String getNotas() { return notas; }
        public void setNotas(String notas) { this.notas = notas; }
        
        @Override
        public String toString() {
            return String.format("%s - Peso: %.1f kg, IMC: %.2f, Grasa: %.2f%%", 
                fecha, peso, imc, grasaCorporal);
        }
    }
    
    public static class EntrenamientoRealizado implements Serializable {
        private static final long serialVersionUID = 1L;
        private LocalDateTime fechaHora;
        private String tipoEntrenamiento;
        private String nivel;
        private int duracionMinutos;
        private String ejerciciosRealizados;
        private String notas;
        
        public EntrenamientoRealizado(String tipoEntrenamiento, String nivel, 
                                     int duracionMinutos, String ejerciciosRealizados) {
            this.fechaHora = LocalDateTime.now();
            this.tipoEntrenamiento = tipoEntrenamiento;
            this.nivel = nivel;
            this.duracionMinutos = duracionMinutos;
            this.ejerciciosRealizados = ejerciciosRealizados;
        }
        
        public LocalDateTime getFechaHora() { return fechaHora; }
        public String getTipoEntrenamiento() { return tipoEntrenamiento; }
        public String getNivel() { return nivel; }
        public int getDuracionMinutos() { return duracionMinutos; }
        public String getEjerciciosRealizados() { return ejerciciosRealizados; }
        public String getNotas() { return notas; }
        public void setNotas(String notas) { this.notas = notas; }
        
        @Override
        public String toString() {
            return String.format("%s - %s (%s) - %d min", 
                fechaHora.toLocalDate(), tipoEntrenamiento, nivel, duracionMinutos);
        }
    }
}

