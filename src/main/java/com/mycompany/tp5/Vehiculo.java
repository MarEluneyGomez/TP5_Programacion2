/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.tp5;

/**
 *
 * @author elune
 */
public class Vehiculo {
    private String patente;
    private String modelo;
    private Motor motor;
    private Conductor conductor;

    public Vehiculo(String patente, String modelo, Motor motor, Conductor conductor) {
        this.patente = patente;
        this.modelo = modelo;
        this.motor = motor;
        this.setConductor(conductor);}

        public Motor getMotor(){
            return motor;
        }

        public Conductor getConductor() {
            return conductor;
        }

    public String getModelo() {
        return modelo;
    }
        
        public void setConductor(Conductor conductor){
         this.conductor = conductor;
        if (conductor!= null && conductor.getVehiculo() != this){ 
            conductor.setVehiculo(this);
        }
    }
    
    @Override
    public String toString() {
        return "Patente: " + patente 
               + ", Modelo: " + modelo
               + ", motor: " + motor
               + ", Conductor: " + (conductor != null ? conductor.getNombre() : "Sin titular");
    
    
    }
}
