/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.tallerdesanta.service;

import com.fasterxml.jackson.core.type.TypeReference;
import com.tallerdesanta.io.FileManager;
import com.tallerdesanta.model.Niño;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
public class NiñoService {
    private List<Niño> listaNiños;
    private final FileManager fileManager;
    private static final String FILE_NAME = "ninos.json";
    
    public NiñoService(FileManager fileManager) {
        this.fileManager = fileManager;
        TypeReference<List<Niño>> typeRef = new TypeReference<List<Niño>>() {};
        
        List<Niño> cargados = fileManager.cargarDatos(FILE_NAME, typeRef);
        if (cargados.isEmpty()) {
            listaNiños = new ArrayList<>();
        } else {
            listaNiños = new ArrayList<>(cargados);
        }
    }

    public List<Niño> getListaNiños() { return listaNiños; }
    
    public void guardarCambios() { fileManager.guardarDatos(listaNiños, FILE_NAME); }

    public boolean registrarNiño(Niño nuevoNiño) { // [cite: 23]
        if (buscarPorIdentificacion(nuevoNiño.getIdentificacion()).isPresent()) {
            return false;
        }
        listaNiños.add(nuevoNiño);
        guardarCambios();
        return true;
    }

    public boolean modificarNiño(String id, String nuevoNombre, int nuevaEdad, String nuevaCiudad, String nuevaDireccion) { // [cite: 24]
        Optional<Niño> niñoOpt = buscarPorIdentificacion(id);
        if (niñoOpt.isPresent()) {
            Niño niño = niñoOpt.get();
            niño.setNombreCompleto(nuevoNombre);
            niño.setEdad(nuevaEdad);
            niño.setCiudad(nuevaCiudad);
            niño.setDireccionDetallada(nuevaDireccion);
            guardarCambios();
            return true;
        }
        return false;
    }

    public int eliminarNiño(String id) { // [cite: 25]
        Optional<Niño> niñoOpt = buscarPorIdentificacion(id);
        if (!niñoOpt.isPresent()) {
            return 0; // No encontrado
        }
        Niño niño = niñoOpt.get();
        if (niño.tieneRegaloAsignado()) {
            return -1; // No se puede eliminar si tiene un regalo asignado.
        }
        listaNiños.remove(niño);
        guardarCambios();
        return 1; // Eliminado con éxito
    }

    public Optional<Niño> buscarPorIdentificacion(String id) { // [cite: 28]
        return listaNiños.stream()
                         .filter(n -> n.getIdentificacion().equalsIgnoreCase(id))
                         .findFirst();
    }
    
    /**
     * Reporte 4: Listado de niños registrados sin regalo asignado. [cite: 46]
     */
    public List<Niño> obtenerNiñosSinRegalo() {
        return listaNiños.stream()
                         .filter(n -> !n.tieneRegaloAsignado())
                         .collect(Collectors.toList());
    }
}
