/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.tallerdesanta.service;

import com.tallerdesanta.model.Niño;
import com.tallerdesanta.model.Regalo;
import java.util.Optional;
public class AsignacionService {
    private final NiñoService niñoService;
    private final RegaloService regaloService;

    public AsignacionService(NiñoService niñoService, RegaloService regaloService) {
        this.niñoService = niñoService;
        this.regaloService = regaloService;
    }

    
    public int asignarRegalo(String idNiño, String codigoRegalo) {
        Optional<Niño> niñoOpt = niñoService.buscarPorIdentificacion(idNiño);
        Optional<Regalo> regaloOpt = regaloService.buscarPorCodigo(codigoRegalo);

        if (!niñoOpt.isPresent()) return 0;
        if (!regaloOpt.isPresent()) return -1;

        Niño niño = niñoOpt.get();
        Regalo regalo = regaloOpt.get();

        if (niño.tieneRegaloAsignado()) {
            return -3;
        }
        
        if (regalo.getCantidadDisponible() <= 0) {
            return -2;
        }
        
        // 1. Asignar el regalo al niño
        niño.setRegaloAsignado(regalo);
        
        // 2. Descontar automáticamente la cantidad disponible 
        regalo.setCantidadDisponible(regalo.getCantidadDisponible() - 1);
        
        // 3. Marcar el regalo como asignado 
        regalo.setTieneAsignacion(true); 

        // 4. Guardar cambios
        niñoService.guardarCambios();
        regaloService.guardarCambios();
        
        return 1; // Éxito
    }
    
    
    public Optional<Regalo> buscarAsignacionPorNiño(String idNiño) {
        return niñoService.buscarPorIdentificacion(idNiño)
                          .map(Niño::getRegaloAsignado);
    }
}
