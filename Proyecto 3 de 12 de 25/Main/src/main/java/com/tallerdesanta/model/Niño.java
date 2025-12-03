/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.tallerdesanta.model;

import java.io.Serializable;
public class Niño implements Serializable {
    private static final long serialVersionUID = 1L;
    
    private String identificacion; // Identificación [cite: 23]
    private String nombreCompleto; // Nombre completo
    private int edad; // Edad
    private String ciudad; // Ciudad
    private String direccionDetallada; // Dirección detallada
    
    // Almacena el regalo asignado (null si no tiene)
    private Regalo regaloAsignado; // Un niño solo puede tener un regalo asignado [cite: 33]

    public Niño() { }

    public Niño(String identificacion, String nombreCompleto, int edad, String ciudad, String direccionDetallada) {
        this.identificacion = identificacion;
        this.nombreCompleto = nombreCompleto;
        this.edad = edad;
        this.ciudad = ciudad;
        this.direccionDetallada = direccionDetallada;
        this.regaloAsignado = null; 
    }

    // Getters y Setters
    public String getIdentificacion() { return identificacion; }
    public void setIdentificacion(String identificacion) { this.identificacion = identificacion; }
    public String getNombreCompleto() { return nombreCompleto; }
    public void setNombreCompleto(String nombreCompleto) { this.nombreCompleto = nombreCompleto; }
    public int getEdad() { return edad; }
    public void setEdad(int edad) { this.edad = edad; }
    public String getCiudad() { return ciudad; }
    public void setCiudad(String ciudad) { this.ciudad = ciudad; }
    public String getDireccionDetallada() { return direccionDetallada; }
    public void setDireccionDetallada(String direccionDetallada) { this.direccionDetallada = direccionDetallada; }
    public Regalo getRegaloAsignado() { return regaloAsignado; }
    public void setRegaloAsignado(Regalo regaloAsignado) { this.regaloAsignado = regaloAsignado; }
    
    // Auxiliar para la regla de eliminación [cite: 25]
    public boolean tieneRegaloAsignado() {
        return this.regaloAsignado != null;
    }

    @Override
    public String toString() {
        String regaloInfo = tieneRegaloAsignado() ? regaloAsignado.getNombre() + " (" + regaloAsignado.getCodigo() + ")" : "Ninguno";
        
        return "ID: " + identificacion + 
               " | Nombre: " + nombreCompleto + 
               " | Edad: " + edad +
               " | Ciudad: " + ciudad +
               " | Regalo Asignado: " + regaloInfo;
    }
    
}
