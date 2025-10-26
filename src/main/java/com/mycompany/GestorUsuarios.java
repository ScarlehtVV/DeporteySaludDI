/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany;



import java.io.*;
import java.util.HashMap;
import java.util.Map;

public class GestorUsuarios {
    private static GestorUsuarios instancia;
    private Map<String, Usuario> usuarios;
    private Usuario usuarioActual;
    private static final String ARCHIVO_DATOS = "usuarios.dat";
    
    private GestorUsuarios() {
        usuarios = new HashMap<>();
        cargarUsuarios();
    }
    
    public static GestorUsuarios getInstancia() {
        if (instancia == null) {
            instancia = new GestorUsuarios();
        }
        return instancia;
    }
    
    public boolean registrarUsuario(String username, String password, String nombre) {
        if (usuarios.containsKey(username)) {
            return false; 
        }
        Usuario nuevoUsuario = new Usuario(username, password, nombre);
        usuarios.put(username, nuevoUsuario);
        guardarUsuarios();
        return true;
    }
    
    public boolean iniciarSesion(String username, String password) {
        Usuario usuario = usuarios.get(username);
        if (usuario != null && usuario.getPassword().equals(password)) {
            usuarioActual = usuario;
            return true;
        }
        return false;
    }
    
    public void cerrarSesion() {
        usuarioActual = null;
    }
    
    public Usuario getUsuarioActual() {
        return usuarioActual;
    }
    
    public boolean hayUsuarioLogueado() {
        return usuarioActual != null;
    }
    
    public void actualizarUsuario() {
        if (usuarioActual != null) {
            usuarios.put(usuarioActual.getUsername(), usuarioActual);
            guardarUsuarios();
        }
    }
    
    @SuppressWarnings("unchecked")
    private void cargarUsuarios() {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(ARCHIVO_DATOS))) {
            usuarios = (Map<String, Usuario>) ois.readObject();
        } catch (FileNotFoundException e) {
            
            usuarios = new HashMap<>();
        } catch (IOException | ClassNotFoundException e) {
            e.printStackTrace();
            usuarios = new HashMap<>();
        }
    }
    
    private void guardarUsuarios() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(ARCHIVO_DATOS))) {
            oos.writeObject(usuarios);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}

