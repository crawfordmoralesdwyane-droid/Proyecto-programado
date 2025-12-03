/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.tallerdesanta.view;

import com.tallerdesanta.model.Niño;
import com.tallerdesanta.model.Regalo;
import com.tallerdesanta.service.*;
import java.util.InputMismatchException;
import java.util.List;
import java.util.Optional;
import java.util.Scanner;
public class ConsolaMenu {
    private final Scanner scanner;
    private final NiñoService niñoService;
    private final RegaloService regaloService;
    private final UsuarioService usuarioService;
    private final AsignacionService asignacionService;

    // Constructor 
    public ConsolaMenu(Scanner scanner, NiñoService niñoService, RegaloService regaloService, UsuarioService usuarioService, AsignacionService asignacionService) {
        this.scanner = scanner;
        this.niñoService = niñoService;
        this.regaloService = regaloService;
        this.usuarioService = usuarioService;
        this.asignacionService = asignacionService;
    }

    public void mostrarMenuPrincipal() {
        int opcion = -1;
        while (opcion != 0) {
            System.out.println("\n---MENÚ PRINCIPAL ---");
            System.out.println("1. Gestión de Usuarios");
            System.out.println("2. Gestión de Regalos");
            System.out.println("3. Gestión de Niños");
            System.out.println("4. Asignación de Regalos");
            System.out.println("5. Generación de Reportes");
            System.out.println("0. Salir del Sistema (Guardar y Terminar)");
            System.out.print("Seleccione una opción: ");

            try {
                opcion = scanner.nextInt();
                scanner.nextLine(); 

                switch (opcion) {
                    case 1: gestionarUsuarios(); break; 
                    case 2: mostrarMenuRegalos(); break;
                    case 3: mostrarMenuNiños(); break;
                    case 4: mostrarMenuAsignaciones(); break;
                    case 5: mostrarMenuReportes(); break;
                    case 0: System.out.println("Cerrando sistema..."); break;
                    default: System.out.println("Opción no válida. Intente de nuevo.");
                }
            } catch (InputMismatchException e) {
                System.out.println("ERROR: Entrada inválida. Por favor, ingrese un número.");
                scanner.nextLine(); 
                opcion = -1;
            }
        }
    }
    
    // --- GESTIÓN DE USUARIOS ---
    public boolean gestionarUsuarios() {
        
        
        int opcion = -1;
        while (opcion != 0) {
            System.out.println("\n---GESTIÓN DE USUARIOS ---");
            System.out.println("1. Registrar Nuevo Usuario");
            System.out.println("2. Iniciar Sesión");
            System.out.println("0. Volver");
            System.out.print("Seleccione una opción:");

            try {
                opcion = scanner.nextInt();
                scanner.nextLine(); 

                switch (opcion) {
                    case 1: 
                        registrarUsuario();
                        break;
                    case 2:
                        if (iniciarSesion()) {
                            return true; 
                        } else {
                            System.out.println("Credenciales inválidas. Intente de nuevo.");
                        }
                        break;
                    case 0:
                        return false;
                    default:
                        System.out.println("Opción no válida.");
                }
            } catch (InputMismatchException e) {
                System.out.println("ERROR: Entrada inválida. Por favor, ingrese un número.");
                scanner.nextLine(); 
                opcion = -1;
            }
        }
        return false;
    }
    
    private void registrarUsuario() {
        System.out.print("Ingrese nombre de usuario: ");
        String user = scanner.nextLine();
        System.out.print("Ingrese contraseña: ");
        String pass = scanner.nextLine();
        
        if (usuarioService.registrarUsuario(user, pass)) {
            System.out.println("Usuario registrado con éxito.");
        } else {
            System.out.println("ERROR: El nombre de usuario ya existe.");
        }
    }

    private boolean iniciarSesion() {
        System.out.print("Nombre de usuario: ");
        String user = scanner.nextLine();
        System.out.print("Contraseña: ");
        String pass = scanner.nextLine();
        
        if (usuarioService.iniciarSesion(user, pass)) {
             System.out.println("\nInicio de sesión exitoso. Bienvenido!");
             return true;
        }
        return false;
    }

    
    // --- GESTIÓN DE REGALOS 
    public void mostrarMenuRegalos() {
        int opcion = -1;
        while (opcion != 0) {
            System.out.println("\n---GESTIÓN DE REGALOS ---");
            System.out.println("1. Registrar Regalo");
            System.out.println("2. Modificar Datos de Regalo");
            System.out.println("3. Eliminar Regalo");
            System.out.println("4. Reabastecer Inventario");
            System.out.println("5. Consultar Regalo por Código");
            System.out.println("0. Volver");
            System.out.print("Seleccione una opción: ");
            
            try {
                opcion = scanner.nextInt();
                scanner.nextLine(); 

                switch (opcion) {
                    case 1: registrarRegalo(); break; 
                    case 2: modificarRegalo(); break;
                    case 3: eliminarRegalo(); break;
                    case 4: reabastecerInventario(); break;
                    case 5: consultarRegalo(); break;
                    case 0: break;
                    default: System.out.println("Opción no válida.");
                }
            } catch (InputMismatchException e) {
                System.out.println("ERROR: Entrada inválida. Por favor, ingrese un número.");
                scanner.nextLine(); 
                opcion = -1;
            }
        }
    }
    
    private void registrarRegalo() {
        System.out.print("Ingrese Código: ");
        String codigo = scanner.nextLine();
        System.out.print("Ingrese Nombre: ");
        String nombre = scanner.nextLine();
        System.out.print("Ingrese Descripción: ");
        String descripcion = scanner.nextLine();
        System.out.print("Ingrese Marca: ");
        String marca = scanner.nextLine();
        
        int cantidad = -1;
        while (cantidad < 0) {
            try {
                System.out.print("Ingrese Cantidad Disponible: ");
                cantidad = scanner.nextInt();
                scanner.nextLine();
                if (cantidad < 0) System.out.println("ERROR: La cantidad debe ser cero o positiva.");
            } catch (InputMismatchException e) {
                System.out.println("ERROR: Entrada inválida. Ingrese un número entero.");
                scanner.nextLine();
            }
        }
        
        Regalo nuevoRegalo = new Regalo(codigo, nombre, descripcion, marca, cantidad);
        if (regaloService.registrarRegalo(nuevoRegalo)) {
            System.out.println("Regalo registrado con éxito.");
        } else {
            System.out.println("ERROR: Ya existe un regalo con el código " + codigo);
        }
    }
    
    private void modificarRegalo() {
        System.out.print("Ingrese Código del regalo a modificar: ");
        String codigo = scanner.nextLine();
        
        regaloService.buscarPorCodigo(codigo).ifPresentOrElse(regalo -> {
            System.out.println("Regalo actual: " + regalo.getNombre() + " (" + regalo.getMarca() + ")");
            System.out.print("Nuevo Nombre (" + regalo.getNombre() + "): ");
            String nuevoNombre = scanner.nextLine();
            System.out.print("Nueva Descripción (" + regalo.getDescripcion() + "): ");
            String nuevaDescripcion = scanner.nextLine();
            System.out.print("Nueva Marca (" + regalo.getMarca() + "): ");
            String nuevaMarca = scanner.nextLine();

            
            if (nuevoNombre.isEmpty()) nuevoNombre = regalo.getNombre();
            if (nuevaDescripcion.isEmpty()) nuevaDescripcion = regalo.getDescripcion();
            if (nuevaMarca.isEmpty()) nuevaMarca = regalo.getMarca();
            
            if(regaloService.modificarRegalo(codigo, nuevoNombre, nuevaDescripcion, nuevaMarca)) {
                System.out.println("Regalo modificado con éxito.");
            }
        }, () -> System.out.println("ERROR: Regalo no encontrado."));
    }
    
    private void eliminarRegalo() {
        System.out.print("Ingrese Código del regalo a eliminar: ");
        String codigo = scanner.nextLine();
        
        int resultado = regaloService.eliminarRegalo(codigo);
        switch (resultado) {
            case 1: System.out.println("Regalo eliminado con éxito."); break;
            case 0: System.out.println("ERROR: Regalo no encontrado."); break;
            case -1: System.out.println("ERROR: El regalo tiene asignaciones a niños y no puede ser eliminado."); break;
        }
    }
    
    private void reabastecerInventario() {
        System.out.print("Ingrese Código del regalo a reabastecer: ");
        String codigo = scanner.nextLine();
        
        regaloService.buscarPorCodigo(codigo).ifPresentOrElse(regalo -> {
            System.out.println("Stock actual de " + regalo.getNombre() + ": " + regalo.getCantidadDisponible());
            int cantidad = -1;
            while (cantidad < 1) {
                try {
                    System.out.print("Ingrese Cantidad a agregar: ");
                    cantidad = scanner.nextInt();
                    scanner.nextLine();
                    if (cantidad < 1) System.out.println("ERROR: La cantidad debe ser positiva.");
                } catch (InputMismatchException e) {
                    System.out.println("ERROR: Entrada inválida. Ingrese un número entero.");
                    scanner.nextLine();
                    cantidad = -1;
                }
            }
            if (regaloService.reabastecerInventario(codigo, cantidad)) {
                System.out.println("Inventario reabastecido. Nuevo stock: " + regalo.getCantidadDisponible());
            }
        }, () -> System.out.println("ERROR: Regalo no encontrado."));
    }
    
    private void consultarRegalo() {
        System.out.print("Ingrese Código del regalo a consultar: ");
        String codigo = scanner.nextLine();
        
        regaloService.buscarPorCodigo(codigo).ifPresentOrElse(regalo -> {
            System.out.println("\n--- Detalle del Regalo ---");
            System.out.println("Código: " + regalo.getCodigo());
            System.out.println("Nombre: " + regalo.getNombre());
            System.out.println("Marca: " + regalo.getMarca());
            System.out.println("Descripción: " + regalo.getDescripcion());
            System.out.println("Cantidad Disponible: " + regalo.getCantidadDisponible());
            System.out.println("¿Tiene asignaciones?: " + (regalo.isTieneAsignacion() ? "Sí" : "No"));
        }, () -> System.out.println("ERROR: Regalo no encontrado."));
    }
    
    // --- GESTIÓN DE NIÑOS ---
    public void mostrarMenuNiños() {
        int opcion = -1;
        while (opcion != 0) {
            System.out.println("\n---GESTIÓN DE NIÑOS ---");
            System.out.println("1. Registrar Niño");
            System.out.println("2. Modificar Datos de Niño");
            System.out.println("3. Eliminar Niño");
            System.out.println("4. Consultar Niño por ID");
            System.out.println("0. Volver");
            System.out.print("Seleccione una opción: ");
            
            try {
                opcion = scanner.nextInt();
                scanner.nextLine(); 

                switch (opcion) {
                    case 1: registrarNiño(); break;
                    case 2: modificarNiño(); break;
                    case 3: eliminarNiño(); break;
                    case 4: consultarNiño(); break;
                    case 0: break;
                    default: System.out.println("Opción no válida.");
                }
            } catch (InputMismatchException e) {
                System.out.println("ERROR: Entrada inválida. Por favor, ingrese un número.");
                scanner.nextLine(); 
                opcion = -1;
            }
        }
    }
    
    private void registrarNiño() {
        System.out.print("Ingrese Identificación: ");
        String id = scanner.nextLine();
        System.out.print("Ingrese Nombre Completo: ");
        String nombre = scanner.nextLine();
        
        int edad = -1;
        while (edad < 1 || edad > 100) { // Validacion básica de edad
            try {
                System.out.print("Ingrese Edad: ");
                edad = scanner.nextInt();
                scanner.nextLine();
                if (edad < 1 || edad > 100) System.out.println("ERROR: La edad debe ser entre 1 y 100.");
            } catch (InputMismatchException e) {
                System.out.println("ERROR: Entrada inválida. Ingrese un número entero.");
                scanner.nextLine();
            }
        }
        
        System.out.print("Ingrese Ciudad: ");
        String ciudad = scanner.nextLine();
        System.out.print("Ingrese Dirección Detallada: ");
        String direccion = scanner.nextLine();
        
        Niño nuevoNiño = new Niño(id, nombre, edad, ciudad, direccion);
        if (niñoService.registrarNiño(nuevoNiño)) {
            System.out.println("Niño registrado con éxito.");
        } else {
            System.out.println("ERROR: Ya existe un niño con la identificación " + id);
        }
    }
    
    private void modificarNiño() {
        System.out.print("Ingrese ID del niño a modificar: ");
        String id = scanner.nextLine();
        
        Optional<Niño> niñoOpt = niñoService.buscarPorIdentificacion(id);
        if (niñoOpt.isEmpty()) {
            System.out.println("ERROR: Niño no encontrado.");
            return;
        }
        
        Niño niño = niñoOpt.get();
        System.out.println("Niño actual: " + niño.getNombreCompleto() + " (" + niño.getEdad() + " años)");
        
        System.out.print("Nuevo Nombre Completo (" + niño.getNombreCompleto() + "): ");
        String nuevoNombre = scanner.nextLine();
        
        int nuevaEdad = niño.getEdad();
        boolean edadValida = false;
        while (!edadValida) {
            System.out.print("Nueva Edad (" + niño.getEdad() + "): ");
            String edadStr = scanner.nextLine();
            if (edadStr.isEmpty()) {
                edadValida = true;
            } else {
                try {
                    int tempEdad = Integer.parseInt(edadStr);
                    if (tempEdad < 1 || tempEdad > 100) {
                        System.out.println("ERROR: La edad debe ser entre 1 y 100.");
                    } else {
                        nuevaEdad = tempEdad;
                        edadValida = true;
                    }
                } catch (NumberFormatException e) {
                    System.out.println("ERROR: Entrada inválida. Ingrese un número entero.");
                }
            }
        }
        
        System.out.print("Nueva Ciudad (" + niño.getCiudad() + "): ");
        String nuevaCiudad = scanner.nextLine();
        System.out.print("Nueva Dirección Detallada (" + niño.getDireccionDetallada() + "): ");
        String nuevaDireccion = scanner.nextLine();

        
        if (nuevoNombre.isEmpty()) nuevoNombre = niño.getNombreCompleto();
        if (nuevaCiudad.isEmpty()) nuevaCiudad = niño.getCiudad();
        if (nuevaDireccion.isEmpty()) nuevaDireccion = niño.getDireccionDetallada();
        
        if(niñoService.modificarNiño(id, nuevoNombre, nuevaEdad, nuevaCiudad, nuevaDireccion)) {
            System.out.println("Niño modificado con éxito.");
        }
    }
    
    private void eliminarNiño() {
        System.out.print("Ingrese ID del niño a eliminar: ");
        String id = scanner.nextLine();
        
        int resultado = niñoService.eliminarNiño(id);
        switch (resultado) {
            case 1: System.out.println("Niño eliminado con éxito."); break;
            case 0: System.out.println("ERROR: Niño no encontrado."); break;
            case -1: System.out.println("ERROR: El niño tiene un regalo asignado y no puede ser eliminado."); break;
        }
    }
    
    private void consultarNiño() {
        System.out.print("Ingrese ID del niño a consultar: ");
        String id = scanner.nextLine();
        
        niñoService.buscarPorIdentificacion(id).ifPresentOrElse(niño -> {
            System.out.println("\n--- Detalle del Niño ---");
            System.out.println("ID: " + niño.getIdentificacion());
            System.out.println("Nombre: " + niño.getNombreCompleto());
            System.out.println("Edad: " + niño.getEdad());
            System.out.println("Ciudad: " + niño.getCiudad());
            System.out.println("Dirección: " + niño.getDireccionDetallada());
            System.out.println("Regalo Asignado: " + (niño.tieneRegaloAsignado() ? niño.getRegaloAsignado().getNombre() : "Ninguno"));
        }, () -> System.out.println("ERROR: Niño no encontrado."));
    }

    // --- ASIGNACIÓN DE REGALOS---
    public void mostrarMenuAsignaciones() {
        
        int opcion = -1;
        while (opcion != 0) {
            System.out.println("\n--- 🏷️ ASIGNACIÓN DE REGALOS ---");
            System.out.println("1. Asignar Regalo a Niño");
            System.out.println("2. Buscar Asignaciones por ID de Niño");
            System.out.println("0. Volver");
            System.out.print("Seleccione una opción: ");
            
            try {
                opcion = scanner.nextInt();
                scanner.nextLine(); 

                switch (opcion) {
                    case 1: asignarRegaloNiño(); break;
                    case 2: buscarAsignacionNiño(); break;
                    case 0: break;
                    default: System.out.println("Opción no válida.");
                }
            } catch (InputMismatchException e) {
                System.out.println("ERROR: Entrada inválida. Por favor, ingrese un número.");
                scanner.nextLine(); 
                opcion = -1;
            }
        }
    }

    private void asignarRegaloNiño() {
        System.out.print("ID del Niño: ");
        String idNiño = scanner.nextLine();
        System.out.print("Código del Regalo: ");
        String codigoRegalo = scanner.nextLine();
        
        int resultado = asignacionService.asignarRegalo(idNiño, codigoRegalo);
        
        switch (resultado) {
            case 1: System.out.println("Regalo asignado y inventario descontado con éxito."); break;
            case 0: System.out.println("ERROR: Niño no encontrado."); break;
            case -1: System.out.println("ERROR: Regalo no encontrado."); break;
            case -2: System.out.println("ERROR: Cantidad disponible es cero. No se puede asignar."); break;
            case -3: System.out.println("ERROR: El niño ya tiene un regalo asignado."); break;
        }
    }

    private void buscarAsignacionNiño() {
        System.out.print("ID del Niño: ");
        String idNiño = scanner.nextLine();
        
        asignacionService.buscarAsignacionPorNiño(idNiño).ifPresentOrElse(
            regalo -> {
                System.out.println("ASIGNACIÓN ENCONTRADA:");
                System.out.println("Regalo: " + regalo.getNombre() + " (Cód: " + regalo.getCodigo() + ")");
                System.out.println("Marca: " + regalo.getMarca());
            },
            () -> System.out.println("ℹ️ El niño no posee asignaciones.") // Mensaje de requisito
        );
    }
    
    // --- GENERACIÓN DE REPORTES---
    public void mostrarMenuReportes() {
        int opcion = -1;
        while (opcion != 0) {
            System.out.println("\n--- GENERACIÓN DE REPORTES ---");
            System.out.println("1. Inventario actual de regalos (Reporte 1)");
            System.out.println("2. Listado completo de niños registrados (Reporte 2)");
            System.out.println("3. Detalle de regalos asignados a cada niño (Reporte 3)");
            System.out.println("4. Listado de niños registrados sin regalo (Reporte 4)");
            System.out.println("5. Reporte de regalos por marca (Reporte 5)");
            System.out.println("0. Volver");
            System.out.print("Seleccione una opción: ");
            
            try {
                opcion = scanner.nextInt();
                scanner.nextLine(); 

                switch (opcion) {
                    case 1: reporteInventario(); break;
                    case 2: reporteNiños(); break;
                    case 3: reporteAsignacionesDetalle(); break;
                    case 4: reporteNiñosSinRegalo(); break;
                    case 5: reporteRegalosPorMarca(); break;
                    case 0: break;
                    default: System.out.println("Opción no válida.");
                }
            } catch (InputMismatchException e) {
                System.out.println("ERROR: Entrada inválida. Por favor, ingrese un número.");
                scanner.nextLine(); 
                opcion = -1;
            }
        }
    }
    
    private void reporteInventario() { // Reporte 1: Inventario actual de regalos
        System.out.println("\n--- Reporte 1: Inventario Actual de Regalos ---");
        List<Regalo> regalos = regaloService.getListaRegalos();
        if (regalos.isEmpty()) {
            System.out.println("ℹ️ Inventario vacío.");
            return;
        }
        regalos.forEach(r -> System.out.printf("Cód: %s | Nombre: %s | Marca: %s | Cantidad: %d\n", 
                r.getCodigo(), r.getNombre(), r.getMarca(), r.getCantidadDisponible()));
    }

    private void reporteNiños() { // Reporte 2: Listado completo de niños registrados
        System.out.println("\n--- Reporte 2: Listado Completo de Niños Registrados ---");
        List<Niño> ninos = niñoService.getListaNiños();
        if (ninos.isEmpty()) {
            System.out.println("ℹ️ No hay niños registrados.");
            return;
        }
        ninos.forEach(System.out::println);
    }

    private void reporteAsignacionesDetalle() { // Reporte 3: Detalle de regalos asignados a cada niño
        System.out.println("\n--- Reporte 3: Detalle de Regalos Asignados a Cada Niño ---");
        List<Niño> ninos = niñoService.getListaNiños();
        boolean hayAsignaciones = false;

        for (Niño niño : ninos) {
            if (niño.tieneRegaloAsignado()) {
                System.out.printf("ID: %s | Niño: %s | Regalo: %s (Cód: %s)\n",
                        niño.getIdentificacion(), niño.getNombreCompleto(),
                        niño.getRegaloAsignado().getNombre(), niño.getRegaloAsignado().getCodigo());
                hayAsignaciones = true;
            }
        }
        
        if (!hayAsignaciones) {
            System.out.println("ℹ️ No hay regalos asignados actualmente.");
        }
    }

    private void reporteNiñosSinRegalo() { // Reporte 4: Listado de niño registrados sin regalo asignado
        System.out.println("\n--- Reporte 4: Listado de Niño Registrados sin Regalo Asignado ---");
        List<Niño> sinRegalo = niñoService.obtenerNiñosSinRegalo();
        if (sinRegalo.isEmpty()) {
            System.out.println("Todos los niños registrados tienen un regalo asignado.");
        } else {
            System.out.println("Niños sin regalo:");
            sinRegalo.forEach(n -> System.out.printf("ID: %s | Nombre: %s | Edad: %d\n", 
                    n.getIdentificacion(), n.getNombreCompleto(), n.getEdad()));
        }
    }

    private void reporteRegalosPorMarca() { // Reporte 5: Mostrar todos los regalos según la marca y guardar en TXT
        System.out.print("Ingrese la Marca a buscar: ");
        String marca = scanner.nextLine();
        
        String nombreArchivo = "Reporte_Marca_" + marca.replace(" ", "_");
        
        List<Regalo> regalos = regaloService.generarReportePorMarca(marca, nombreArchivo);
        
        if (regalos.isEmpty()) {
            System.out.println("ℹ️ No se encontraron regalos para la marca " + marca);
        } else {
            System.out.println("\n--- Resultados en Consola (Marca: " + marca + ") ---");
            regalos.forEach(System.out::println);
        }
    }
}
