/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.tallerdesanta.service;

import com.fasterxml.jackson.core.type.TypeReference;
import com.tallerdesanta.io.FileManager;
import com.tallerdesanta.model.Usuario;
import java.util.ArrayList; // Necesario para lista mutable
import java.util.List;
public class UsuarioService {
    private List<Usuario> listaUsuarios;
    private final FileManager fileManager;
    private static final String FILE_NAME = "usuarios.json"; 
    
    public UsuarioService(FileManager fileManager) {
        this.fileManager = fileManager;
        TypeReference<List<Usuario>> typeRef = new TypeReference<List<Usuario>>() {};
        
        List<Usuario> cargados = fileManager.cargarDatos(FILE_NAME, typeRef);
        
        // ¡ESTA ES LA CORRECCIÓN CLAVE!
        if (cargados == null || cargados.isEmpty()) {
            listaUsuarios = new ArrayList<>(); // Crea una lista vacía y mutable
        } else {
            // Copia los elementos cargados a un nuevo ArrayList mutable
            listaUsuarios = new ArrayList<>(cargados); 
        }
    }
    
    public void guardarCambios() {
        fileManager.guardarDatos(listaUsuarios, FILE_NAME);
    }
    
    /**
     * Registro de usuarios[cite: 12].
     */
    public boolean registrarUsuario(String nombreUsuario, String contrasena) {
        if (listaUsuarios.stream().anyMatch(u -> u.getNombreUsuario().equalsIgnoreCase(nombreUsuario))) {
            return false; // Usuario duplicado
        }
        
        Usuario nuevoUsuario = new Usuario(nombreUsuario, contrasena);
        listaUsuarios.add(nuevoUsuario); // Esto solo funciona si listaUsuarios es mutable
        guardarCambios();
        return true;
    }
    
    /**
     * Inicio de sesión validando credenciales[cite: 13].
     */
    public boolean iniciarSesion(String nombreUsuario, String contrasena) {
        return listaUsuarios.stream()
                .filter(u -> u.getNombreUsuario().equalsIgnoreCase(nombreUsuario))
                .anyMatch(u -> u.getContrasena().equals(contrasena)); 
    }
}
