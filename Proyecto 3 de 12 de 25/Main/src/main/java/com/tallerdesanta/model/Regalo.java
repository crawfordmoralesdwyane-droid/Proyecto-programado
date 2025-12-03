/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.tallerdesanta.model;

import java.io.Serializable;
public class Regalo implements Serializable {
    private static final long serialVersionUID = 1L;
    
    private String codigo; // Código
    private String nombre; // Nombre
    private String descripcion; // Descripción
    private String marca; // Marca
    private int cantidadDisponible; // Cantidad disponible [cite: 17]
    
    // Opcional para la regla de eliminación: [cite: 19]
    private boolean tieneAsignacion = false; 

    public Regalo() { }

    public Regalo(String codigo, String nombre, String descripcion, String marca, int cantidadDisponible) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.marca = marca;
        this.cantidadDisponible = cantidadDisponible;
    }

    // Getters y Setters
    public String getCodigo() { return codigo; }
    public void setCodigo(String codigo) { this.codigo = codigo; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }
    public String getMarca() { return marca; }
    public void setMarca(String marca) { this.marca = marca; }
    public int getCantidadDisponible() { return cantidadDisponible; }
    public void setCantidadDisponible(int cantidadDisponible) { this.cantidadDisponible = cantidadDisponible; }
    public boolean isTieneAsignacion() { return tieneAsignacion; }
    public void setTieneAsignacion(boolean tieneAsignacion) { this.tieneAsignacion = tieneAsignacion; }
    
    @Override
    public String toString() {
        return "  [Cód: " + codigo + 
               "] Nombre: " + nombre + 
               ", Marca: " + marca + 
               ", Cantidad: " + cantidadDisponible + 
               ", Asignado: " + (tieneAsignacion ? "Sí" : "No");
    }
    
}
