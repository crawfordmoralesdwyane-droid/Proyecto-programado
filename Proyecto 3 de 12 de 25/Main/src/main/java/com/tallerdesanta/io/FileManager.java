/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.tallerdesanta.io;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.core.type.TypeReference;
import java.io.File;
import java.io.IOException;
import java.util.Collections;
import java.util.List;
public class FileManager {
    private final ObjectMapper mapper = new ObjectMapper();
    private static final String DATA_DIR = "data/";

    public FileManager() {
        // Asegura que el directorio 'data/' exista
        new File(DATA_DIR).mkdirs();
    }

    /**
     * Guarda una lista de objetos en un archivo JSON.
     */
    public <T> void guardarDatos(List<T> data, String fileName) {
        File file = new File(DATA_DIR + fileName);
        try {
            mapper.writerWithDefaultPrettyPrinter().writeValue(file, data);
        } catch (IOException e) {
            System.err.println("❌ ERROR IO: No se pudieron guardar los datos en " + fileName + ".");
        }
    }

    /**
     * Carga una lista de objetos desde un archivo JSON.
     * Devuelve una lista vacía e inmutable si falla la carga o el archivo está vacío.
     */
    public <T> List<T> cargarDatos(String fileName, TypeReference<List<T>> typeReference) {
        File file = new File(DATA_DIR + fileName);
        if (!file.exists() || file.length() == 0) {
            // Inicializa con lista vacía inmutable
            return Collections.emptyList();
        }

        try {
            return mapper.readValue(file, typeReference);
        } catch (IOException e) {
            System.err.println("❌ ERROR IO: No se pudieron cargar los datos desde " + fileName + ". " + e.getMessage());
            return Collections.emptyList();
        }
    }
}
