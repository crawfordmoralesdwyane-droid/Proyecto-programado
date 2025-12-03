/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.tallerdesanta.service;

import com.fasterxml.jackson.core.type.TypeReference;
import com.tallerdesanta.io.FileManager;
import com.tallerdesanta.model.Regalo;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
public class RegaloService {
    private List<Regalo> listaRegalos;
    private final FileManager fileManager;
    private static final String FILE_NAME = "regalos.json";
    
    public RegaloService(FileManager fileManager) {
        this.fileManager = fileManager;
        TypeReference<List<Regalo>> typeRef = new TypeReference<List<Regalo>>() {};
        
        List<Regalo> cargados = fileManager.cargarDatos(FILE_NAME, typeRef);
        if (cargados.isEmpty()) {
            listaRegalos = new ArrayList<>();
        } else {
            listaRegalos = new ArrayList<>(cargados); 
        }
    }

    public List<Regalo> getListaRegalos() { return listaRegalos; }
    
    public void guardarCambios() { fileManager.guardarDatos(listaRegalos, FILE_NAME); }
    
    public Optional<Regalo> buscarPorCodigo(String codigo) {
        return listaRegalos.stream()
                         .filter(r -> r.getCodigo().equalsIgnoreCase(codigo))
                         .findFirst();
    }

    public boolean registrarRegalo(Regalo nuevoRegalo) { 
        if (buscarPorCodigo(nuevoRegalo.getCodigo()).isPresent()) {
            return false; 
        }
        listaRegalos.add(nuevoRegalo);
        guardarCambios();
        return true;
    }

    public boolean modificarRegalo(String codigo, String nuevoNombre, String nuevaDescripcion, String nuevaMarca) { 
        Optional<Regalo> regaloOpt = buscarPorCodigo(codigo);
        if (regaloOpt.isPresent()) {
            Regalo regalo = regaloOpt.get();
            regalo.setNombre(nuevoNombre);
            regalo.setDescripcion(nuevaDescripcion);
            regalo.setMarca(nuevaMarca);
            guardarCambios();
            return true;
        }
        return false;
    }

    public int eliminarRegalo(String codigo) { 
        Optional<Regalo> regaloOpt = buscarPorCodigo(codigo);
        if (!regaloOpt.isPresent()) {
            return 0; // No encontrado
        }
        Regalo regalo = regaloOpt.get();
        if (regalo.isTieneAsignacion()) {
            return -1; // No se puede eliminar si tiene un niño asignado.
        }
        
        listaRegalos.remove(regalo);
        guardarCambios();
        return 1; // Eliminado
    }

    public boolean reabastecerInventario(String codigo, int cantidad) { 
        if (cantidad <= 0) return false;
        
        Optional<Regalo> regaloOpt = buscarPorCodigo(codigo);
        if (regaloOpt.isPresent()) {
            Regalo regalo = regaloOpt.get();
            regalo.setCantidadDisponible(regalo.getCantidadDisponible() + cantidad);
            guardarCambios();
            return true;
        }
        return false;
    }
    
    
    public List<Regalo> generarReportePorMarca(String marca, String fileName) {
        List<Regalo> regalosPorMarca = listaRegalos.stream()
            .filter(r -> r.getMarca().equalsIgnoreCase(marca))
            .collect(Collectors.toList());
        
        
        new File("reportes").mkdirs();
        
        try (PrintWriter writer = new PrintWriter(new FileWriter("reportes/" + fileName + ".txt"))) {
            if (regalosPorMarca.isEmpty()) {
                writer.println("No se encontraron regalos para la marca: " + marca);
            } else {
                writer.println("--- Reporte de Regalos para la Marca: " + marca.toUpperCase() + " ---");
                regalosPorMarca.forEach(r -> writer.println(r.toString()));
                System.out.println("Reporte de marca guardado en reportes/" + fileName + ".txt");
            }
        } catch (IOException e) {
            System.err.println("ERROR: Al guardar el reporte por marca.");
        }
        
        return regalosPorMarca;
    }
}
