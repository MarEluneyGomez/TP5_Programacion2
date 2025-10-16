/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.tp5;

/**
 *
 * @author elune
 */
public class Conductor {
    private String nombre;
    private String Licencia;
    private Vehiculo vehiculo;

    public Conductor(String nombre, String Licencia, Vehiculo vehiculo) {
        this.nombre = nombre;
        this.Licencia = Licencia;
        this.setVehiculo(vehiculo);
    }

    public Vehiculo getVehiculo() {
        return vehiculo;
    }
          
    public void setVehiculo(Vehiculo vehiculo){
    this.vehiculo = vehiculo;
    if (vehiculo!= null && vehiculo.getConductor() != this){ 
        vehiculo.setConductor(this);
        }
    }

    public String getNombre() {
        return nombre;
    }
    
    
    @Override
    public String toString() {
        return "Nombre: " + nombre 
               + ", Licencia tipo: " + Licencia
               + ", Vehiculo: " + (vehiculo != null ? vehiculo.getModelo() : "Sin titular");
    }
    
    
    
}
