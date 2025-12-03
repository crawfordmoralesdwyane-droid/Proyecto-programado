/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.tallerdesanta;

import com.tallerdesanta.io.FileManager;
import com.tallerdesanta.service.*;
import com.tallerdesanta.view.ConsolaMenu; 
import java.util.Scanner;
import java.io.File;
public class Main {

    public static void main(String[] args) {
        
        Scanner scanner = new Scanner(System.in);
        FileManager fileManager = new FileManager();
        
        
        UsuarioService usuarioService = new UsuarioService(fileManager); 
        RegaloService regaloService = new RegaloService(fileManager);     
        NiñoService niñoService = new NiñoService(fileManager);           
        AsignacionService asignacionService = new AsignacionService(niñoService, regaloService);
        ConsolaMenu menu = new ConsolaMenu(scanner, niñoService, regaloService, usuarioService, asignacionService);

        System.out.println("---Bienvenido al Sistema 'El Taller de Santa'---");

        //Ejecutar el menú
        if (menu.gestionarUsuarios()) {
            menu.mostrarMenuPrincipal();
        }
        
        //Guardar todos los datos al salir 
        usuarioService.guardarCambios();
        regaloService.guardarCambios();
        niñoService.guardarCambios(); 
        
        System.out.println("Datos guardados. ¡Sistema finalizado!");
        scanner.close();
    }
    }

